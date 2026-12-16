# Busca e geração

[`ChatServices`](ChatServices.java) coordena o processamento. O [`ChatController`](../controllers/ChatController.java) recebe o JSON de `POST /api/v1/messages`, chama o serviço com a pergunta e o histórico e devolve o texto em `answer`.

## Normalização e vetores

[`TextNormalizer`](TextNormalizer.java) aplica as mesmas regras às perguntas da base e às mensagens do visitante. Ele tira acentos, converte para minúsculas, filtra palavras comuns como “de” e “um” e padroniza algumas variações. Por exemplo, “cancelamento de ingressos” e “cancelar um ingresso” viram os termos `cancelar` e `ingresso`. Termos como `meia-entrada` e códigos como `clb-08` permanecem inteiros.

Na inicialização, [`VectorizerService`](VectorizerService.java) atribui um índice a cada termo encontrado nas **perguntas** do dataset. O vetor guarda quantas vezes cada termo aparece. Palavras que não estão no vocabulário são ignoradas. A base fica vetorizada em memória para as próximas requisições.

## Seleção do contexto

[`KnnService`](KnnService.java) compara o vetor da consulta com os da base usando similaridade de cosseno e ordena do mais próximo para o mais distante. Um vetor sem termos reconhecidos recebe similaridade zero. O valor `0.35` em `ChatServices` é o limiar usado para o primeiro resultado da busca.

Se a pergunta atual ficar abaixo desse limiar, o serviço tenta buscar com a última pergunta do visitante junto da atual. Se a segunda busca também ficar abaixo, a API devolve uma mensagem de falta de contexto. Quando o melhor resultado passa pelo limiar, são selecionadas até oito respostas distintas entre os resultados com similaridade positiva. Assim, perguntas alternativas que compartilham a mesma resposta ocupam um único lugar no contexto.

## Resposta e histórico

[`GeminiService`](GeminiService.java) envia ao modelo as instruções do assistente separadas dos dados da requisição, que incluem as respostas recuperadas, a conversa recente e a pergunta atual. O histórico ajuda a interpretar expressões como “esse plano” e “e no sábado?”. As regras e os preços vêm da base. Os papéis `visitor` e `bot` no histórico são rótulos enviados pelo cliente.

O histórico serve à requisição atual e a API não persiste sessões. Se o SDK lançar um `ServerException`, o serviço devolve diretamente a resposta mais próxima do dataset. Esse fallback pode cobrir só parte de uma pergunta que cruza assuntos.
