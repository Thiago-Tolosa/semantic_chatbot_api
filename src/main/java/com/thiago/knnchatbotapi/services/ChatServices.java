package com.thiago.knnchatbotapi.services;

import com.google.genai.errors.ServerException;
import com.thiago.knnchatbotapi.data.ChatDataset;
import com.thiago.knnchatbotapi.dto.ChatHistoryMessage;
import com.thiago.knnchatbotapi.dto.ChatHistoryMessage.Role;
import com.thiago.knnchatbotapi.models.SimilarityResult;
import com.thiago.knnchatbotapi.models.TrainingExample;
import com.thiago.knnchatbotapi.models.TrainingExampleVectorized;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class ChatServices {

    private static final double MIN_SIMILARITY = 0.35;
    private static final int MAX_HISTORY_MESSAGES = 8;
    private static final int MAX_CONTEXT_ANSWERS = 8;

    private final VectorizerService vectorizer;
    private final List<TrainingExampleVectorized> vectorizedExamples;
    private final KnnService knnService = new KnnService();
    private final GeminiService geminiService;

    public String answer(String message, List<ChatHistoryMessage> history) {
        List<ChatHistoryMessage> recentHistory = history.subList(
                Math.max(0, history.size() - MAX_HISTORY_MESSAGES), history.size());

        List<SimilarityResult> matches = findMatches(message);
        if (matches.getFirst().similarity() < MIN_SIMILARITY && message != null && !message.isBlank()) {
            String previousQuestion = recentHistory.reversed().stream()
                    .filter(entry -> entry.role() == Role.VISITOR)
                    .map(ChatHistoryMessage::text)
                    .findFirst()
                    .orElse("");
            if (!previousQuestion.isEmpty()) {
                matches = findMatches(previousQuestion + "\n" + message);
            }
        }

        SimilarityResult bestMatch = matches.getFirst();

        if (bestMatch.similarity() < MIN_SIMILARITY) {
            return "Não encontrei essa informação na base do CineClub Indie. "
                    + "Posso ajudar com sessões, ingressos, planos do Clube e detalhes para a sua visita.";
        }

        Set<String> includedAnswers = new HashSet<>();
        String context = matches.stream()
                .filter(match -> match.similarity() > 0)
                .filter(match -> includedAnswers.add(match.example().example().answer()))
                .limit(MAX_CONTEXT_ANSWERS)
                .map(match -> """
                Pergunta: %s
                Resposta: %s
                """.formatted(
                        match.example().example().question(),
                        match.example().example().answer()
                ))
                .collect(Collectors.joining("\n---\n"));

        String conversation = recentHistory.stream()
                .map(entry -> (entry.role() == Role.VISITOR ? "Visitante: " : "Bot: ") + entry.text())
                .collect(Collectors.joining("\n"));

        try {
            return geminiService.answer(message, context, conversation);
        } catch (ServerException exception) {
            return bestMatch.example().example().answer();
        }
    }

    private List<SimilarityResult> findMatches(String question) {
        return knnService.findNearest(vectorizer.vectorize(question), vectorizedExamples, vectorizedExamples.size());
    }

    public ChatServices( GeminiService geminiService ) {
        this.geminiService = geminiService;
        ChatDataset dataset = new ChatDataset();

        TextNormalizer normalizer = new TextNormalizer();
        this.vectorizer = new VectorizerService(normalizer);

        List<String> questions = dataset.getData()
                .stream()
                .map(TrainingExample::question)
                .toList();

        vectorizer.buildVocabulary(questions);

        this.vectorizedExamples = dataset.getData()
                .stream()
                .map(example -> new TrainingExampleVectorized(
                        example,
                        vectorizer.vectorize(example.question())
                ))
                .toList();
    }
}
