package com.thiago.knnchatbotapi.services;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;

public class TextNormalizer {

    private static final Set<String> STOP_WORDS = Set.of(
            "a", "o", "as", "os", "um", "uma", "uns", "umas",
            "de", "do", "da", "dos", "das", "em", "no", "na", "nos", "nas",
            "ao", "aos", "e", "que", "eu", "voce"
    );

    private static final Map<String, String> EQUIVALENCES = Map.of(
            "ingressos", "ingresso",
            "sessoes", "sessao",
            "cancelamento", "cancelar",
            "cancelamentos", "cancelar"
    );

    private static final Pattern ACCENTS = Pattern.compile("\\p{M}+");
    private static final Pattern HALF_PRICE = Pattern.compile("\\bmeias?[-\\s]+entradas?\\b");
    private static final Pattern MILLIMETERS = Pattern.compile("\\b([0-9]+)\\s+mm\\b");
    private static final Pattern TOKEN = Pattern.compile(
            "\\b(?:meia-entrada|[a-z]{2,}-[0-9]+|[a-z0-9]+)\\b"
    );

    public List<String> tokenize(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }

        String normalized = ACCENTS.matcher(Normalizer.normalize(text, Normalizer.Form.NFD))
                .replaceAll("")
                .toLowerCase(Locale.ROOT);
        normalized = HALF_PRICE.matcher(normalized).replaceAll("meia-entrada");
        normalized = MILLIMETERS.matcher(normalized).replaceAll("$1mm");

        return TOKEN.matcher(normalized).results()
                .map(MatchResult::group)
                .filter(token -> !STOP_WORDS.contains(token))
                .map(token -> EQUIVALENCES.getOrDefault(token, token))
                .toList();
    }
}
