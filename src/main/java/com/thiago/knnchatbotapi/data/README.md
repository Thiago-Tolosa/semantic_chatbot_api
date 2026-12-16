# Base de conhecimento do CineClub

[`ChatDataset.java`](ChatDataset.java) guarda os dados do cinema fictício em grupos de perguntas com uma resposta em comum. As seções cobrem funcionamento, salas, ingressos, Clube CineClub, sessões especiais, Café-Bistrô e acessibilidade.

Cada chamada a `add` recebe a resposta primeiro e depois as formas de perguntar sobre ela. As perguntas vão para o índice de busca. A resposta entra no contexto do Gemini quando uma delas é recuperada pelo KNN.

## Como incluir uma pergunta

Se a informação já está na base, acrescente uma variação ao grupo que tem a resposta. Por exemplo, o grupo de trocas pode reunir “Qual o prazo para trocar a sessão?” e “Comprei pro horário errado. Dá pra mudar pelo site?”. Quando a política mudar, atualize a resposta do grupo e revise outros grupos que mencionam a mesma regra.

Para um assunto novo, crie um grupo com a regra completa. Inclua as condições que mudam a resposta, como dia, horário, plano ou sala. Depois teste pelo endpoint com uma frase diferente das que foram cadastradas. Assim você verifica se o vocabulário recupera o assunto com o jeito de falar de quem vai usar o chat.

Use a base para dados que o assistente pode explicar, como os horários recorrentes e a regra em caso de chuva no Terraço. Os códigos `CLB-02` e `CLB-08` ficam na base porque ajudam a explicar regras de reserva e cobertura do plano.
