# CineClub Indie Chatbot API

O CineClub Indie é um cinema de rua fictício que exibe filmes em 35 mm, organiza sessões com debate e tem uma sala ao ar livre. Esta API é o assistente do cinema. Ela ajuda o visitante a escolher uma sessão, comparar os planos do Clube e descobrir coisas como o que acontece com o ingresso se chover no Terraço.

O projeto implementa a busca em Java com KNN e similaridade de cosseno. O Gemini recebe os resultados dessa busca e redige a resposta. A API foi feita com Java 25 e Spring Boot.

[Experimente o chat do CineClub Indie](https://cineclub-indie-frontend.vercel.app/). Após um período de inatividade, a primeira resposta pode levar cerca de um minuto.

O [código do frontend](https://github.com/Thiago-Tolosa/chatbot_movie_theater_front) fica em um repositório separado. Em desenvolvimento, o Vite encaminha as chamadas para a API local na porta `8080`.

## Rodando localmente

Você precisa do JDK 25 e de uma chave da API do Gemini. Copie [`.env.example`](.env.example) para `.env` na raiz e preencha `GEMINI_API_KEY` e `GEMINI_MODEL`. Para integrar um frontend em outra origem, configure `CORS_ALLOWED_ORIGINS` com os endereços permitidos, separados por vírgula.

No Windows, rode na raiz do projeto.

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS, use `sh ./mvnw spring-boot:run`. No IntelliJ, também dá para executar a classe `KnnChatbotApiApplication`.

A porta padrão é `8080`. Faça um `GET` em `http://localhost:8080/api/v1/health` para verificar se o servidor subiu.

## Conversando com o assistente

Envie um `POST` para `http://localhost:8080/api/v1/messages` com `Content-Type: application/json`.

```json
{ "message": "Como funciona a Sessão Secreta?" }
```

A resposta tem um campo `answer`. O texto pode variar conforme o modelo configurado.

```json
{ "answer": "A Sessão Secreta acontece toda quarta, às 21h. O ingresso custa R$ 20,00 e o título só é revelado na sala." }
```

Também dá pra experimentar com perguntas como “O que acontece se chover na sessão do Terraço?”, “Quanto pago no Noitão com o Plano Película?” ou “Não sei o que perguntar. Por onde começo?”.

### Perguntas de continuação

Para uma pergunta como “E quanto custa?”, envie as mensagens anteriores em `history`, da mais antiga para a mais recente. Use `visitor` para a pessoa e `bot` para o assistente. A pergunta atual vai em `message`.

```json
{
  "message": "E quanto custa?",
  "history": [
    { "role": "visitor", "text": "Como funciona a Sessão Secreta?" },
    { "role": "bot", "text": "É uma sessão às quartas, às 21h, com título revelado na sala." }
  ]
}
```

`history` é opcional. A API usa até as oito mensagens anteriores mais recentes e valida o limite de 4.000 caracteres por item do histórico. A conversa fica por conta do cliente. Quando a geração é chamada, o contexto recuperado, a pergunta e o histórico usado são enviados ao Gemini.

## Como a resposta é montada

1. **Na inicialização**, a API normaliza as perguntas do dataset e monta um vocabulário. Cada pergunta vira um vetor de contagens, com uma posição por termo do vocabulário. Essa representação é conhecida como *bag of words*.
2. **Quando chega uma pergunta**, o KNN calcula a similaridade de cosseno entre o vetor da pergunta e os vetores da base. Se o melhor resultado ficar abaixo de `0.35`, a busca tenta de novo com a última pergunta do visitante, quando houver. Se continuar abaixo do limiar, o bot responde que não encontrou a informação.
3. **Com contexto suficiente**, a API seleciona até oito respostas distintas da base. O Gemini recebe esse contexto junto com a pergunta e o histórico recente. Essa combinação de busca com geração é o RAG. Se o SDK lançar um `ServerException`, a API usa a resposta mais próxima da base.

A busca depende das palavras que aparecem nas perguntas cadastradas. O normalizador aproxima `ingressos` de `ingresso` e `35 mm` de `35mm`. Para outras formas de perguntar a mesma coisa, a base usa perguntas alternativas com a mesma resposta. Os dados descrevem regras e horários recorrentes do cinema. Compras, reservas, lugares disponíveis e a programação em tempo real ficam fora do escopo da API.

Os detalhes da implementação estão no [guia dos serviços](src/main/java/com/thiago/knnchatbotapi/services/README.md). Para acrescentar uma regra do cinema ou uma nova forma de perguntar, veja o [guia do dataset](src/main/java/com/thiago/knnchatbotapi/data/README.md).

## Testes

Com o `.env` configurado, execute `sh ./mvnw test` ou `.\mvnw.cmd test` no Windows. A suíte verifica a normalização, o contrato do histórico e a recuperação de contexto em casos como a comparação de plano com evento. Os testes do endpoint simulam as respostas do Gemini.

## Docker e Render

```sh
docker build -t cineclub-indie-api .
docker run --rm -p 8080:8080 --env-file .env cineclub-indie-api
```

O [`render.yaml`](render.yaml) descreve o serviço Docker e aponta o health check para `/api/v1/health`. No deploy, configure `GEMINI_API_KEY`, `GEMINI_MODEL` e `CORS_ALLOWED_ORIGINS` no ambiente da plataforma. A aplicação lê `PORT` do ambiente e usa `8080` por padrão.

## Licença

[MIT](LICENSE).
