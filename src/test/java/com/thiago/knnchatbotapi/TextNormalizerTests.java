package com.thiago.knnchatbotapi;

import com.thiago.knnchatbotapi.services.TextNormalizer;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class TextNormalizerTests {

    private final TextNormalizer normalizer = new TextNormalizer();

    @Test
    void normalizesEquivalentWordingForRetrieval() {
        assertThat(normalizer.tokenize("Cancelamento de ingressos"))
                .containsExactlyElementsOf(normalizer.tokenize("cancelar um ingresso"))
                .containsExactly("cancelar", "ingresso");
    }

    @Test
    void preservesMeaningfulTermsAndCodes() {
        assertThat(normalizer.tokenize("Sessões em 35 mm e 35mm, sem meias-entradas antes de 21h. Não após CLB-02."))
                .containsExactly("sessao", "35mm", "35mm", "sem", "meia-entrada",
                        "antes", "21h", "nao", "apos", "clb-02");
    }
}
