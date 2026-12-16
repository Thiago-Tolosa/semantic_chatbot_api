package com.thiago.knnchatbotapi;

import com.thiago.knnchatbotapi.config.CorsConfig;
import com.thiago.knnchatbotapi.config.RateLimitFilter;
import com.thiago.knnchatbotapi.services.GeminiService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class ChatHistoryTests {

    @Autowired
    private WebApplicationContext applicationContext;

    @MockitoBean
    private GeminiService geminiService;

    private MockMvc mvc;

    @Test
    void exposesRetryAfterOnCrossOriginRateLimitResponses() throws Exception {
        String origin = "https://cineclub.example";
        MockMvc rateLimitedMvc = MockMvcBuilders.webAppContextSetup(applicationContext)
                .addFilters(new CorsConfig(origin).apiCorsFilter().getFilter(), new RateLimitFilter())
                .build();

        for (int attempt = 0; attempt < 10; attempt++) {
            rateLimitedMvc.perform(post("/api/v1/messages")
                            .header(HttpHeaders.ORIGIN, origin)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{\"message\":\"zzzz\"}"))
                    .andExpect(status().isOk());
        }

        rateLimitedMvc.perform(post("/api/v1/messages")
                        .header(HttpHeaders.ORIGIN, origin)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"message\":\"zzzz\"}"))
                .andExpect(status().isTooManyRequests())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, origin))
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.RETRY_AFTER))
                .andExpect(header().string(HttpHeaders.RETRY_AFTER, "6"));
    }

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.webAppContextSetup(applicationContext).build();
    }

    @Test
    void usesHistoryForAFollowUp() throws Exception {
        given(geminiService.answer(
                eq("E quanto custa?"),
                contains("A Sessão Secreta acontece toda quarta"),
                eq("Visitante: Como funciona a Sessão Secreta?\nBot: É uma sessão com o título revelado na sala.")))
                .willReturn("A Sessão Secreta custa R$ 20,00.");

        mvc.perform(post("/api/v1/messages").contentType(MediaType.APPLICATION_JSON).content("""
                {
                  "message": "E quanto custa?",
                  "history": [
                    { "role": "visitor", "text": "Como funciona a Sessão Secreta?" },
                    { "role": "bot", "text": "É uma sessão com o título revelado na sala." }
                  ]
                }
                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.answer").value("A Sessão Secreta custa R$ 20,00."));
    }

    @Test
    void acceptsRequestsWithoutHistory() throws Exception {
        given(geminiService.answer(eq("Como funciona o cinema ao ar livre?"), contains("A Sala Terraço tem 60 lugares"), eq("")))
                .willReturn("As sessões ao ar livre acontecem na Sala Terraço.");

        mvc.perform(post("/api/v1/messages").contentType(MediaType.APPLICATION_JSON).content("""
                { "message": "Como funciona o cinema ao ar livre?" }
                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.answer").value("As sessões ao ar livre acontecem na Sala Terraço."));
    }

    @Test
    void rejectsAnUnknownHistoryRole() throws Exception {
        mvc.perform(post("/api/v1/messages").contentType(MediaType.APPLICATION_JSON).content("""
                {
                  "message": "Como funciona o cinema ao ar livre?",
                  "history": [{ "role": "other", "text": "Mensagem anterior" }]
                }
                """))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(geminiService);
    }

    @Test
    void retrievesBothPlanAndEventDetailsWithoutDuplicateAnswers() throws Exception {
        String eventFact = "Na noite da última sexta-feira do mês";
        given(geminiService.answer(
                eq("Tenho o Plano Película. Quanto pago no Noitão e posso sair e voltar depois da 1h?"),
                argThat(context -> context.contains(eventFact)
                        && context.indexOf(eventFact) == context.lastIndexOf(eventFact)
                        && context.contains("O Plano Película custa R$ 59,90")
                        && context.contains("R$ 30,00")
                        && context.contains("não poderá voltar")),
                eq("")))
                .willReturn("Você paga R$ 30,00. Depois da 1h, quem sair não pode voltar.");

        mvc.perform(post("/api/v1/messages").contentType(MediaType.APPLICATION_JSON).content("""
                { "message": "Tenho o Plano Película. Quanto pago no Noitão e posso sair e voltar depois da 1h?" }
                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.answer").value("Você paga R$ 30,00. Depois da 1h, quem sair não pode voltar."));
    }

    @Test
    void retrievesTopicsAndStarterQuestions() throws Exception {
        String question = "Que assuntos você pode responder? Não sei por onde começar.";
        given(geminiService.answer(
                eq(question),
                argThat(context -> context.contains("Posso te ajudar a conhecer o CineClub Indie")
                        && context.contains("Se quiser uma ideia pra começar")
                        && context.contains("Qual plano inclui filmes em 35 mm?")),
                eq("")))
                .willReturn("Posso falar sobre sessões, planos e ingressos. Que tal perguntar sobre a Sessão Secreta?");

        mvc.perform(post("/api/v1/messages").contentType(MediaType.APPLICATION_JSON).content("""
                { "message": "Que assuntos você pode responder? Não sei por onde começar." }
                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.answer").value(
                        "Posso falar sobre sessões, planos e ingressos. Que tal perguntar sobre a Sessão Secreta?"));
    }

    @Test
    void recognizesAShortClubCode() throws Exception {
        given(geminiService.answer(eq("CLB-08"), contains("O código CLB-08 aparece"), eq("")))
                .willReturn("O Plano Sessão não cobre a sessão escolhida.");

        mvc.perform(post("/api/v1/messages").contentType(MediaType.APPLICATION_JSON).content("""
                { "message": "CLB-08" }
                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.answer").value("O Plano Sessão não cobre a sessão escolhida."));
    }
}
