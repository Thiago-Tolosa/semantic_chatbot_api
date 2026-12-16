package com.thiago.knnchatbotapi.data;

import com.thiago.knnchatbotapi.models.TrainingExample;

import java.util.ArrayList;
import java.util.List;

public class ChatDataset {

    private final List<TrainingExample> data;

    public ChatDataset() {
        List<TrainingExample> examples = new ArrayList<>();

        // Conheça o CineClub
        add(examples, """
                Posso te ajudar a conhecer o CineClub Indie e planejar sua visita. Posso explicar como
                funcionam as salas e as sessões especiais, comparar os planos do Clube, informar preços
                e regras dos ingressos e tirar dúvidas sobre acessibilidade e o Café-Bistrô.
                Se quiser uma ideia pra começar, pergunte: “Como funciona a Sessão Secreta?”,
                “Qual plano inclui filmes em 35 mm?” ou “O que acontece se chover no Terraço?”.
                """,
                "Me diga o que você pode responder",
                "Sobre o que posso perguntar?",
                "O que você sabe sobre o CineClub?",
                "Não sei o que perguntar. Por onde começo?",
                "Com o que você consegue me ajudar?",
                "Que tipo de dúvida você responde?",
                "Me dá algumas ideias de perguntas");
        add(examples, """
                O CineClub Indie é um cinema independente de rua com filmes autorais, clássicos restaurados,
                mostras temáticas, sessões em película e um Café-Bistrô. A programação inclui a Sessão Secreta,
                o Cineclube com Debate e o Noitão da Madrugada.
                """,
                "Oi, tudo bem?",
                "Olá, o que é o CineClub Indie?",
                "É minha primeira visita. O que tem de diferente nesse cinema?",
                "Quero conhecer o CineClub. Que tipo de filme passa aí?");
        add(examples, """
                O CineClub Indie funciona todos os dias, das 13h às 23h30. A bilheteria física e os totens
                abrem 30 minutos antes da primeira sessão do dia. Eventos como o Noitão têm horário próprio.
                """,
                "Que horas o cineclub abre e fecha?",
                "Qual o horário de funcionamento aos domingos?",
                "A bilheteria abre quanto tempo antes da primeira sessão?");
        add(examples, """
                Filmes estrangeiros passam com áudio original e legendas em português. A exceção é a matinê
                infantil de domingo, às 14h, que é dublada.
                """,
                "Os filmes estrangeiros são dublados ou legendados?",
                "Tem sessão infantil dublada no domingo?",
                "Vou com crianças. Qual sessão tem áudio em português?");
        add(examples, """
                Você pode entrar até 15 minutos após o horário marcado. Passado esse prazo, a porta fecha
                sem reembolso. Antes do filme, há cerca de cinco minutos de avisos e programação local.
                """,
                "Até quantos minutos de atraso posso entrar?",
                "Tô atrasado uns 10 minutos, ainda consigo entrar na sala?",
                "Se eu atrasar 20 minutos, perco o ingresso?");
        add(examples, """
                Se uma queda de energia, falha de áudio ou problema de projeção durar mais de 15 minutos,
                todas as pessoas presentes recebem um voucher digital de cortesia válido por 60 dias.
                """,
                "O que acontece se o projetor quebrar no meio do filme?",
                "Caiu a energia e a sessão parou. Ganho um voucher?",
                "Quanto tempo vale o voucher por falha na projeção?");
        add(examples, """
                O uso de celular com a tela acesa é proibido durante a exibição. A primeira ocorrência
                gera uma advertência verbal. Em caso de reincidência, a pessoa pode ser convidada a sair
                sem reembolso.
                """,
                "Posso mexer no celular durante a sessão?",
                "Pode usar tela acesa na sala de cinema?");

        // Salas e formatos
        add(examples, """
                A Sala Lumière tem 120 lugares em poltronas tradicionais, projeção digital 4K, projeção
                em película de 35 mm e som Dolby Atmos. Recebe estreias, clássicos em 35 mm e mostras principais.
                """,
                "Qual sala do CineClub passa filmes em 35 mm?",
                "O que tem na Sala Lumière?",
                "Qual sala tem som Atmos e projeção 4K?");
        add(examples, """
                A Sala Varda tem 48 lugares em poltronas duplas tipo sofá. É uma sala intimista com acústica
                voltada para a voz, usada para filmes autorais e para o Cineclube com Debate.
                """,
                "Qual sala tem poltrona dupla tipo sofá?",
                "Como é a Sala Varda?",
                "Em qual sala passam os filmes autorais?");
        add(examples, """
                A Sala Terraço tem 60 lugares ao ar livre e recebe sessões depois das 19h30.
                Cada pessoa usa um fone sem fio individual para ouvir o filme.
                """,
                "Como funciona o cinema ao ar livre?",
                "Na Sala Terraço o som sai por fones?",
                "Que horas acontecem as sessões do Terraço?");
        add(examples, """
                Se chover antes da sessão na Sala Terraço ou nos primeiros 30 minutos, ela vai para uma sala
                coberta se houver disponibilidade. Caso contrário, é emitido um voucher válido por 60 dias.
                """,
                "O que acontece se chover na sessão do Terraço?",
                "Comprei ingresso pro cinema ao ar livre e começou a chover. E agora?",
                "Chuva antes do filme no Terraço dá direito a voucher?");

        // Ingressos e visita
        add(examples, """
                Na programação regular, de segunda a quarta, o ingresso custa R$ 28,00 inteira e R$ 14,00 meia.
                De quinta a domingo e nos feriados, custa R$ 38,00 inteira e R$ 19,00 meia. Sessões em 35 mm
                e mostras especiais custam R$ 42,00 inteira e R$ 21,00 meia. A Sessão Secreta custa R$ 20,00
                por ingresso, com preço promocional único.
                """,
                "Quanto custa o ingresso avulso do CineClub?",
                "É mais barato ir ao cinema durante a semana?",
                "Quanto pago de meia num domingo?",
                "Qual é o preço de uma sessão em película 35 mm?",
                "Quero ver uma mostra especial. Quanto é a inteira?");
        add(examples, """
                O CineClub aceita meia-entrada para estudantes com CIE/DNE vigente, pessoas com 60 anos ou mais,
                pessoas com deficiência e um acompanhante, professores da rede pública e jovens com ID Jovem.
                Apresente o documento original ou digital oficial na entrada, inclusive em compras online.
                """,
                "Quem tem direito à meia-entrada?",
                "Comprei meia online. Preciso mostrar a carteirinha na porta?",
                "Acompanhante de pessoa com deficiência também paga meia?",
                "Estudante, professor de escola pública e idoso pagam meia?");
        add(examples, """
                Para sessões classificadas até 16 anos, menores abaixo da idade indicada podem entrar
                acompanhados de responsável legal ou com autorização assinada. Sessões de 18 anos são
                restritas a maiores de idade, mesmo se o menor estiver acompanhado.
                """,
                "Meu filho tem 12 anos. Pode entrar numa sessão de 16 comigo?",
                "Acompanhado dos pais, menor pode ver filme de 18 anos?",
                "Como funciona a classificação indicativa do CineClub?");
        add(examples, """
                Você pode pedir estorno integral ou trocar assento ou sessão pelo site até duas horas antes
                do horário marcado. Depois desse limite, a troca e o reembolso não estão disponíveis.
                """,
                "Posso cancelar meu ingresso e receber o dinheiro de volta?",
                "Qual o prazo para trocar a sessão ou remarcar meu ingresso?",
                "Comprei pro horário errado. Dá pra mudar pelo site?");
        add(examples, """
                O site aceita cartão de crédito, débito e Pix. Os totens aceitam cartão de crédito, débito
                ou aproximação. Dinheiro é aceito somente na bilheteria física.
                """,
                "Quais formas de pagamento o cinema aceita?",
                "Dá pra pagar via Pix no totem?",
                "Consigo comprar ingresso em dinheiro na bilheteria?");
        add(examples, """
                O mapa segura os assentos escolhidos por 10 minutos enquanto você paga. O QR Code de
                pagamento por Pix também vale por 10 minutos. Se expirar, volte à seleção de assentos
                para gerar uma nova cobrança.
                """,
                "Quanto tempo meu assento fica reservado antes de pagar?",
                "Meu Pix venceu. Como faço pra comprar o ingresso?",
                "Por que meu lugar saiu do carrinho?");
        add(examples, """
                Após a aprovação do pagamento, o QR Code do ingresso fica em Meus Ingressos no site e
                também é enviado por e-mail. Mostre o QR Code ao chegar à sala. Em caso de meia-entrada
                ou ingresso do Clube, leve o documento correspondente.
                """,
                "Preciso imprimir o ingresso ou posso mostrar no celular?",
                "Onde acho o QR Code do meu ingresso?",
                "O ingresso comprado pelo site chega por e-mail?");

        // Clube CineClub
        add(examples, """
                O Plano Sessão custa R$ 29,90 por mês e dá quatro ingressos mensais para a programação
                regular de segunda a quarta. Mostras, sessões em 35 mm e pré-estreias ficam fora do plano,
                que também não inclui desconto no Café-Bistrô nem ingresso para acompanhante.
                """,
                "Quais são os benefícios do Plano Sessão?",
                "Qual é o plano mais barato e quantos ingressos ele dá?",
                "Posso usar o Plano Sessão no sábado ou em uma sessão 35 mm?");
        add(examples, """
                O Plano Película custa R$ 59,90 por mês e dá ingressos ilimitados todos os dias, incluindo
                mostras, 35 mm e pré-estreias. Inclui 10% de desconto no Café-Bistrô. Para o Noitão,
                o plano dá acesso ao ingresso com preço de assinante.
                """,
                "Como funciona o Plano Película?",
                "Quero ver clássicos em 35 mm e mostras sem pagar o plano mais caro. Qual escolher?",
                "Quanto custa o Plano Película e qual o desconto no café?");
        add(examples, """
                O Plano Curador custa R$ 89,90 por mês e dá ingressos ilimitados todos os dias, incluindo
                mostras, 35 mm e pré-estreias. Inclui um ingresso grátis para acompanhante por mês, em qualquer
                dia, 15% de desconto no Café-Bistrô e pré-venda do Noitão e de pré-estreias 48 horas antes.
                """,
                "O que vem no Plano Curador?",
                "Qual plano dá ingresso grátis pra acompanhante?",
                "Qual assinatura tem pré-venda antecipada do Noitão?");
        add(examples, """
                O Sessão custa R$ 29,90 e cobre quatro sessões regulares por mês, de segunda a quarta.
                O Película custa R$ 59,90 e atende quem quer ir em qualquer dia e ver mostras, 35 mm e
                pré-estreias. O Curador custa R$ 89,90 e soma um ingresso mensal para acompanhante,
                desconto maior no Café-Bistrô e acesso à pré-venda.
                """,
                "Qual é a diferença entre Sessão, Película e Curador?",
                "Que planos o CineClub oferece?",
                "Vou muito ao cinema e às vezes levo alguém. Qual assinatura vale mais a pena?");
        add(examples, """
                A assinatura é pessoal e intransferível. A entrada exige documento com foto para conferir
                o titular. O Plano Curador inclui um ingresso grátis para acompanhante por mês.
                """,
                "Posso emprestar minha assinatura pra outra pessoa?",
                "Dá pra usar meu plano pra outra pessoa entrar no meu lugar?");
        add(examples, """
                Você pode manter até duas reservas futuras simultâneas pelo Clube. Se aparecer CLB-02,
                você atingiu esse limite. Cancele uma reserva ativa dentro do prazo ou faça check-in
                em uma das sessões reservadas para liberar vaga.
                """,
                "Quantas reservas posso manter no Clube ao mesmo tempo?",
                "Não tô conseguindo reservar um terceiro filme. Como libero uma vaga?",
                "Apareceu CLB-02 ao reservar. O que significa?");
        add(examples, """
                O código CLB-08 aparece quando o Plano Sessão não cobre a sessão escolhida. O plano
                vale para programação regular de segunda a quarta. Para ir de quinta a domingo,
                assistir a uma mostra ou ver um filme em 35 mm, você pode comprar ingresso avulso
                ou usar um plano Película ou Curador.
                """,
                "O que significa CLB-08?",
                "Meu Plano Sessão deu erro ao tentar reservar uma mostra. Por quê?");
        add(examples, """
                Faltar a uma sessão reservada pelo Clube sem cancelar com duas horas de antecedência
                gera um alerta. Duas faltas no mesmo mês bloqueiam novas reservas pelo Clube por sete dias.
                """,
                "O que acontece se eu faltar a uma sessão reservada pelo Clube?",
                "Faltei duas vezes no mês. Por quanto tempo fico sem reservar?");
        add(examples, """
                Você pode pausar a assinatura por até 30 dias uma vez a cada 12 meses. Faça a pausa
                pelo painel da conta no site.
                """,
                "Vou viajar. Posso congelar minha assinatura por um mês?",
                "Quantas vezes consigo pausar o plano do Clube?");
        add(examples, """
                O Clube não tem fidelidade. O upgrade entra em vigor na hora com cobrança proporcional.
                O downgrade e o cancelamento passam a valer no fim do ciclo já pago. A mudança pode ser
                solicitada no painel da conta no site.
                """,
                "O clube tem fidelidade? Posso cancelar quando quiser?",
                "Se eu fizer upgrade hoje, quando o plano novo começa?",
                "Quando começa a valer a troca pra um plano mais barato?");

        // Programação e eventos
        add(examples, """
                Na noite da última sexta-feira do mês, o Noitão começa à meia-noite, na virada para
                sábado, e vai até as 6h de sábado. São três filmes temáticos e um café da manhã simples
                ao final. O ingresso custa R$ 55,00, ou R$ 30,00 para assinantes Película e Curador.
                Pode levar manta e almofada pequena. Depois da 1h, quem sair do prédio não poderá voltar.
                """,
                "Como funciona o Noitão da Madrugada?",
                "O Noitão é de quinta pra sexta ou de sexta pra sábado?",
                "Quanto pago no Noitão se tenho o Plano Película?",
                "Posso sair e voltar depois da 1h no Noitão?",
                "O Noitão tem café da manhã e pode levar cobertor?");
        add(examples, """
                A Sessão Secreta acontece toda quarta, às 21h, por R$ 20,00 com preço promocional único.
                O site divulga o gênero, a década e a duração. O título só é revelado na sala quando
                as luzes se apagam.
                """,
                "Como funciona a Sessão Secreta?",
                "Vocês contam qual é o filme surpresa antes de comprar?",
                "Que dia tem filme surpresa e quanto custa?");
        add(examples, """
                O Cineclube com Debate acontece toda quinta, às 20h, na Sala Varda. Depois do filme,
                há 30 minutos de conversa aberta com um crítico ou convidado.
                """,
                "Tem alguma sessão com conversa depois do filme?",
                "Como funciona o Cineclube com Debate?",
                "Quero discutir o filme com outras pessoas. Qual sessão vocês indicam?");
        add(examples, """
                A Sessão Sensorial, também chamada Sessão Azul, acontece no primeiro sábado do mês
                às 14h. Tem meia-luz, volume reduzido e portas livres para circular, com adaptação
                para pessoas autistas ou com hipersensibilidade sensorial.
                """,
                "Tem sessão adaptada para pessoas autistas?",
                "Quando acontece a Sessão Azul?",
                "Quero uma sessão com som mais baixo e luz acesa. Tem alguma?");
        add(examples, """
                A Sessão Bebê a Bordo acontece toda quarta, às 14h, para responsáveis com bebês de
                até 18 meses. Ela oferece volume suave, ar-condicionado ameno e trocador na sala.
                """,
                "Dá pra ir ao cinema com um bebê de 10 meses?",
                "Quando é a sessão Bebê a Bordo?",
                "Qual sessão tem trocador e volume mais baixo para bebês?");
        add(examples, """
                A Mostra de Curtas Locais recebe filmes de até 20 minutos de diretores independentes.
                Envie um link privado do Vimeo ou YouTube na aba de submissões do site. Os selecionados
                passam antes dos longas em cartaz e precisam ser entregues em DCP.
                """,
                "Como inscrevo meu curta na mostra do CineClub?",
                "Meu filme tem 15 minutos. Posso mandar um link privado pra seleção?");
        add(examples, """
                A locação de salas e as sessões escolares estão disponíveis de segunda a sexta,
                das 9h às 12h, com agendamento de pelo menos 15 dias de antecedência.
                """,
                "Posso agendar uma sessão escolar de manhã?",
                "Dá pra alugar uma sala para meu grupo? Com quanto tempo marco?");

        // Café, conveniência e acessibilidade
        add(examples, """
                O Café-Bistrô serve cafés especiais, chás, vinhos em taça, cervejas artesanais,
                quiches, bolos e pipoca artesanal com manteiga de ervas ou azeite trufado.
                """,
                "O que tem pra comer e beber no Café-Bistrô?",
                "Tem pipoca tradicional ou algum sabor diferente?",
                "Vocês servem café especial e vinho?");
        add(examples, """
                Taças e garrafas de vidro ficam fora das salas. Para bebidas compradas no Café-Bistrô,
                o CineClub usa um copo reutilizável com caução de R$ 10,00. O valor é devolvido por
                inteiro quando você entrega o copo no balcão depois da sessão.
                """,
                "Por que cobraram dez reais pelo copo?",
                "Posso entrar na sala com taça de vinho ou garrafa de vidro?",
                "Como recupero a caução do copo reutilizável?");
        add(examples, """
                Você pode levar lanches secos, sem cheiro forte, em embalagem silenciosa. Refeições
                quentes de fora e bebidas alcoólicas trazidas de fora ficam fora das salas.
                """,
                "Pode levar comida de fora pro cinema?",
                "Posso levar meu próprio lanche ou entrar com uma refeição quente?");
        add(examples, """
                O estacionamento conveniado ao lado custa R$ 18,00 por até quatro horas.
                Valide o ticket na bilheteria. O bicicletário no pátio externo é gratuito.
                Leve seu próprio cadeado.
                """,
                "Onde posso estacionar e quanto custa?",
                "Vou de bicicleta. Tem bicicletário?",
                "Como valido o ticket do estacionamento?");
        add(examples, """
                Pets podem ficar no pátio e no Café-Bistrô. Dentro das salas de projeção, o acesso
                é permitido apenas para cães-guia identificados.
                """,
                "O CineClub é pet friendly?",
                "Posso ir ao Café-Bistrô com meu cachorro e depois entrar na sala?",
                "Cão-guia pode acompanhar na sessão?");
        add(examples, """
                Itens encontrados ficam na recepção por 30 dias. Após o prazo, roupas e objetos
                comuns vão para doação e documentos oficiais são entregues aos Correios.
                """,
                "Esqueci meu casaco na sala. Onde procuro?",
                "Tem achados e perdidos? Por quanto tempo guardam os objetos?");
        add(examples, """
                O CineClub tem elevador e lugares sinalizados para cadeirantes com assento para
                acompanhante ao lado. Há empréstimo gratuito de fones para audiodescrição, conectados
                ao Wi-Fi interno da sala. Sessões com legenda descritiva trazem o selo CC.
                """,
                "As salas têm acesso para cadeirante e lugar para acompanhante?",
                "Tem audiodescrição e como pego um fone emprestado?",
                "O que quer dizer o selo CC na programação?",
                "Quais recursos de acessibilidade o CineClub oferece?");

        data = List.copyOf(examples);
    }

    public List<TrainingExample> getData() {
        return data;
    }

    private static void add(List<TrainingExample> examples, String answer, String... questions) {
        String response = answer.strip().replaceAll("\\R\\s*", " ");
        for (String question : questions) {
            examples.add(new TrainingExample(question, response));
        }
    }
}
