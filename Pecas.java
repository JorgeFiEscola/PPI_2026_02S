import java.util.Scanner;

// Gerenciar peças (opção 7 do administrador)
// O funcionário também usa esta classe para solicitar peças (pelo AtendimentoFuncionario)
// Precisa do menu.java na mesma pasta (usa lerInt, lerDouble e os dados dos atendimentos)
//
// Pensando no banco de dados (SQL): os vetores abaixo viram as colunas de uma tabela "pecas"
// (nome, quantidade, valor, fornecedor, previsao, atendimento, situacao)
// e cada posição do vetor vira uma linha da tabela
public class Pecas {

    // limite de peças que dá pra guardar
    static final int LIMITE = 100;

    // previsão que as peças vindas do cadastro de serviços recebem quando ainda não estão na oficina
    // (o chefe pode trocar depois em: Alterar peça > Previsão de chegada)
    static final String PREVISAO_PADRAO = "7 dias (padrao)";

    // Vetores que guardam as peças (a mesma posição nos vetores é a mesma peça)
    static String[] pecaNome = new String[LIMITE];        // nome da peça
    static int[] pecaQuantidade = new int[LIMITE];        // quantidade necessária
    static double[] pecaValor = new double[LIMITE];       // valor unitário (0 = ainda não definido)
    static String[] pecaFornecedor = new String[LIMITE];  // de onde a peça vem
    static String[] pecaPrevisao = new String[LIMITE];    // previsão de chegada
    static int[] pecaAtendimento = new int[LIMITE];       // número do atendimento que precisa da peça
    static String[] pecaSituacao = new String[LIMITE];    // Pendente ou Recebida
    static int[] pecaServico = new int[LIMITE];           // posição do serviço (no menu) que usa a peça (-1 = não veio de um serviço)
    static int[] pecaPosicao = new int[LIMITE];           // posição da peça dentro desse serviço

    // quantidade de peças já registradas (também é a próxima posição livre dos vetores)
    static int totalPecas = 0;

    // ==================== MENU DO ADMINISTRADOR ====================
    static void menuPecas(Scanner sc) {
        int opcao = -1;

        // repete até a pessoa digitar 0
        while (opcao != 0) {

            // alerta pro chefe: peças pendentes que ainda não têm previsão de chegada
            avisarSemPrevisao();

            System.out.println("\n=== GERENCIAR PECAS ===");
            System.out.println("1 - Cadastrar peca");
            System.out.println("2 - Listar pecas");
            System.out.println("3 - Consultar pecas pendentes");
            System.out.println("4 - Buscar peca (nome ou placa)");
            System.out.println("5 - Alterar peca");
            System.out.println("6 - Marcar peca como recebida");
            System.out.println("7 - Excluir peca");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = menu.lerInt(sc);

            if (opcao == 1) {
                cadastrarPeca(sc);
            } else if (opcao == 2) {
                listarPecas(true);
            } else if (opcao == 3) {
                listarPendentes(true);
            } else if (opcao == 4) {
                buscarPeca(sc);
            } else if (opcao == 5) {
                alterarPeca(sc);
            } else if (opcao == 6) {
                marcarRecebida(sc);
            } else if (opcao == 7) {
                excluirPeca(sc);
            } else if (opcao == 0) {
                System.out.println("Voltando ao menu...");
            } else {
                System.out.println("Opcao invalida!");
            }
        }
    }

    // ==================== CADASTRAR (CHEFE) ====================
    static void cadastrarPeca(Scanner sc) {

        if (totalPecas >= LIMITE) {
            System.out.println("Limite de pecas atingido!");
            return;
        }

        if (menu.totalAtendimentos == 0) {
            System.out.println("Nenhum atendimento registrado. Registre o atendimento primeiro.");
            return;
        }

        System.out.print("Numero do atendimento que precisa da peca: ");
        int atendimento = menu.lerInt(sc);

        // a peça tem que estar ligada a um atendimento que existe
        if (atendimento < 1 || atendimento > menu.totalAtendimentos) {
            System.out.println("Atendimento nao existe. Registre o atendimento primeiro.");
            return;
        }

        if (menu.status[atendimento - 1].equals("Entregue")) {
            System.out.println("Esse atendimento ja foi entregue.");
            return;
        }

        System.out.print("Nome da peca: ");
        String nome = sc.nextLine();
        System.out.print("Quantidade: ");
        int quantidade = menu.lerInt(sc);
        System.out.print("Valor unitario R$ (0 se ainda nao souber): ");
        double valor = menu.lerDouble(sc);
        System.out.print("Fornecedor (Enter se nao souber): ");
        String fornecedor = sc.nextLine();
        System.out.print("Previsao de chegada dd/mm/aaaa (Enter se nao souber): ");
        String previsao = sc.nextLine();

        // valida os campos obrigatórios
        if (nome.isBlank() || quantidade < 1 || valor < 0 || !Double.isFinite(valor)) {
            System.out.println("Dados invalidos! Cadastro cancelado.");
            return;
        }

        if (fornecedor.isBlank()) {
            fornecedor = "A definir";
        }
        if (previsao.isBlank()) {
            previsao = "A definir";
        }

        adicionarPeca(nome, quantidade, valor, fornecedor, previsao, atendimento);

        System.out.println("Peca cadastrada! O atendimento " + atendimento + " ficou como: Aguardando peca");
    }

    // ==================== SOLICITAR (FUNCIONÁRIO) ====================
    // O funcionário só informa a peça e a quantidade.
    // O chefe depois preenche valor, fornecedor e previsão (opção 5 do menu de peças)
    static void solicitarPeca(Scanner sc, int atendimento) {

        if (totalPecas >= LIMITE) {
            System.out.println("Limite de pecas atingido!");
            return;
        }

        if (menu.status[atendimento - 1].equals("Entregue")) {
            System.out.println("Esse atendimento ja foi entregue.");
            return;
        }

        System.out.print("Nome da peca necessaria: ");
        String nome = sc.nextLine();
        System.out.print("Quantidade: ");
        int quantidade = menu.lerInt(sc);

        if (nome.isBlank() || quantidade < 1) {
            System.out.println("Dados invalidos! Solicitacao cancelada.");
            return;
        }

        adicionarPeca(nome, quantidade, 0, "A definir", "A definir", atendimento);

        System.out.println("Solicitacao registrada! O chefe vai informar valor e previsao de chegada.");
        System.out.println("O atendimento " + atendimento + " ficou como: Aguardando peca");
    }

    // Guarda a peça nos vetores (é usada pelo chefe e pelo funcionário)
    // Se for ligar no banco, é aqui que entra o INSERT
    static void adicionarPeca(String nome, int quantidade, double valor, String fornecedor, String previsao, int atendimento) {
        pecaNome[totalPecas] = nome;
        pecaQuantidade[totalPecas] = quantidade;
        pecaValor[totalPecas] = valor;
        pecaFornecedor[totalPecas] = fornecedor;
        pecaPrevisao[totalPecas] = previsao;
        pecaAtendimento[totalPecas] = atendimento;
        pecaSituacao[totalPecas] = "Pendente";
        pecaServico[totalPecas] = -1;
        pecaPosicao[totalPecas] = -1;

        // aumenta o total (a próxima posição livre passa a ser a seguinte)
        totalPecas++;

        // o atendimento fica esperando a peça chegar
        menu.status[atendimento - 1] = "Aguardando peca";
    }

    // ==================== PEÇAS DO CADASTRO DE SERVIÇOS ====================
    // O cadastro de serviços (menu.java) chama este método para cada peça do serviço.
    //   servico     = posição do serviço nos vetores do menu
    //   posicaoPeca = posição da peça dentro desse serviço
    //   disponivel  = true  -> a peça já está na oficina (estoque): fica registrada como Recebida
    //   disponivel  = false -> a peça ainda vai chegar: fica Pendente com a previsão padrão
    //                          e o atendimento passa para "Aguardando peca"
    static void registrarPecaDoServico(String nome, double valor, boolean disponivel, int atendimento, int servico, int posicaoPeca) {

        if (totalPecas >= LIMITE) {
            System.out.println("Limite de pecas atingido! A peca " + nome + " nao entrou no Gerenciar Pecas.");
            return;
        }

        if (menu.status[atendimento - 1].equals("Entregue")) {
            System.out.println("Atendimento ja entregue. A peca " + nome + " nao entrou no Gerenciar Pecas.");
            return;
        }

        if (disponivel) {

            // já tem na oficina: só registra, sem mudar o status do atendimento
            pecaNome[totalPecas] = nome;
            pecaQuantidade[totalPecas] = 1;
            pecaValor[totalPecas] = valor;
            pecaFornecedor[totalPecas] = "Estoque da oficina";
            pecaPrevisao[totalPecas] = "Ja disponivel";
            pecaAtendimento[totalPecas] = atendimento;
            pecaSituacao[totalPecas] = "Recebida";
            pecaServico[totalPecas] = servico;
            pecaPosicao[totalPecas] = posicaoPeca;
            totalPecas++;

        } else {

            // ainda vai chegar: o adicionarPeca já deixa Pendente e muda o status do atendimento
            adicionarPeca(nome, 1, valor, "A definir", PREVISAO_PADRAO, atendimento);
            pecaServico[totalPecas - 1] = servico;
            pecaPosicao[totalPecas - 1] = posicaoPeca;
        }
    }

    // ==================== CONSULTAR ====================
    // admin = true mostra o valor da peça (o funcionário não vê o valor)
    static void listarPecas(boolean admin) {

        if (totalPecas == 0) {
            System.out.println("Nenhuma peca cadastrada!");
        } else {
            for (int i = 0; i < totalPecas; i++) {
                mostrarPeca(i, admin);
            }
        }
    }

    static void listarPendentes(boolean admin) {

        boolean achou = false;

        for (int i = 0; i < totalPecas; i++) {
            if (pecaSituacao[i].equals("Pendente")) {
                mostrarPeca(i, admin);
                achou = true;
            }
        }

        if (!achou) {
            System.out.println("Nenhuma peca pendente!");
        }
    }

    // mostra só as peças de um atendimento (usado nos detalhes do atendimento)
    static void listarPecasDoAtendimento(int atendimento, boolean admin) {

        boolean achou = false;

        for (int i = 0; i < totalPecas; i++) {
            if (pecaAtendimento[i] == atendimento) {
                mostrarPeca(i, admin);
                achou = true;
            }
        }

        if (!achou) {
            System.out.println("Nenhuma peca para este atendimento.");
        }
    }

    static void buscarPeca(Scanner sc) {

        System.out.print("Digite o nome da peca ou a placa do veiculo: ");
        String busca = sc.nextLine().trim();

        boolean encontrou = false;

        for (int i = 0; i < totalPecas; i++) {
            String placa = menu.placasAtendimento[pecaAtendimento[i] - 1];

            if (pecaNome[i].equalsIgnoreCase(busca) || placa.equalsIgnoreCase(busca)) {
                mostrarPeca(i, true);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Peca nao encontrada!");
        }
    }

    // mostra os dados de uma peça (i é a posição no vetor)
    static void mostrarPeca(int i, boolean admin) {

        System.out.println("\nPeca " + (i + 1));
        System.out.println("Nome: " + pecaNome[i]);
        System.out.println("Quantidade: " + pecaQuantidade[i]);

        if (admin) {
            if (pecaValor[i] == 0) {
                System.out.println("Valor unitario: a definir");
            } else {
                System.out.printf("Valor unitario: R$ %.2f%n", pecaValor[i]);
            }
        }

        System.out.println("Fornecedor: " + pecaFornecedor[i]);
        System.out.println("Atendimento: " + pecaAtendimento[i] + " (placa " + menu.placasAtendimento[pecaAtendimento[i] - 1] + ")");
        if (pecaServico[i] >= 0) {
            System.out.println("Servico: " + menu.descricaoServicos[pecaServico[i]]);
        }
        System.out.println("Previsao de chegada: " + pecaPrevisao[i]);
        System.out.println("Situacao: " + pecaSituacao[i]);
    }

    // ==================== ALTERAR ====================
    static void alterarPeca(Scanner sc) {

        if (totalPecas == 0) {
            System.out.println("Nenhuma peca cadastrada!");
            return;
        }

        System.out.print("Numero da peca na lista: ");
        int numero = menu.lerInt(sc);

        if (numero < 1 || numero > totalPecas) {
            System.out.println("Peca nao encontrada!");
            return;
        }

        int i = numero - 1;
        mostrarPeca(i, true);

        System.out.println("\nO que deseja alterar?");
        System.out.println("1 - Quantidade");
        System.out.println("2 - Valor unitario");
        System.out.println("3 - Fornecedor");
        System.out.println("4 - Previsao de chegada");
        System.out.println("0 - Cancelar");
        System.out.print("Escolha: ");
        int campo = menu.lerInt(sc);

        if (campo == 1) {

            System.out.print("Nova quantidade: ");
            int quantidade = menu.lerInt(sc);
            if (quantidade < 1) {
                System.out.println("Quantidade invalida!");
            } else {
                pecaQuantidade[i] = quantidade;
                System.out.println("Peca alterada!");
            }

        } else if (campo == 2) {

            System.out.print("Novo valor unitario R$: ");
            double valor = menu.lerDouble(sc);
            if (valor < 0 || !Double.isFinite(valor)) {
                System.out.println("Valor invalido!");
            } else {
                pecaValor[i] = valor;
                System.out.println("Peca alterada!");
            }

        } else if (campo == 3) {

            System.out.print("Novo fornecedor: ");
            String fornecedor = sc.nextLine();
            if (fornecedor.isBlank()) {
                System.out.println("Fornecedor invalido!");
            } else {
                pecaFornecedor[i] = fornecedor;
                System.out.println("Peca alterada!");
            }

        } else if (campo == 4) {

            System.out.print("Nova previsao de chegada (dd/mm/aaaa): ");
            String previsao = sc.nextLine();
            if (previsao.isBlank()) {
                System.out.println("Previsao invalida!");
            } else {
                pecaPrevisao[i] = previsao;
                System.out.println("Peca alterada!");
            }

        } else if (campo == 0) {

            System.out.println("Alteracao cancelada.");

        } else {

            System.out.println("Opcao invalida!");
        }
    }

    // ==================== RECEBER ====================
    static void marcarRecebida(Scanner sc) {

        if (totalPecas == 0) {
            System.out.println("Nenhuma peca cadastrada!");
            return;
        }

        System.out.print("Numero da peca na lista: ");
        int numero = menu.lerInt(sc);

        if (numero < 1 || numero > totalPecas) {
            System.out.println("Peca nao encontrada!");
            return;
        }

        int i = numero - 1;

        if (pecaSituacao[i].equals("Recebida")) {
            System.out.println("Essa peca ja foi marcada como recebida!");
            return;
        }

        pecaSituacao[i] = "Recebida";

        // se a peça veio do cadastro de serviços, a situação lá também passa a ser Disponivel
        if (pecaServico[i] >= 0) {
            menu.statusPeca[pecaServico[i]][pecaPosicao[i]] = "Disponivel";
        }

        System.out.println("Peca marcada como recebida!");

        // se não sobrou peça pendente, o atendimento volta pra manutenção
        liberarAtendimento(pecaAtendimento[i]);
    }

    // ==================== EXCLUIR ====================
    static void excluirPeca(Scanner sc) {

        if (totalPecas == 0) {
            System.out.println("Nenhuma peca cadastrada!");
            return;
        }

        System.out.print("Numero da peca na lista: ");
        int numero = menu.lerInt(sc);

        if (numero < 1 || numero > totalPecas) {
            System.out.println("Peca nao encontrada!");
            return;
        }

        int i = numero - 1;

        // peça recebida faz parte do histórico do atendimento, então não pode ser excluída
        if (pecaSituacao[i].equals("Recebida")) {
            System.out.println("Peca recebida faz parte do historico e nao pode ser excluida.");
            return;
        }

        // peça que veio de um serviço cadastrado também não é excluída (o serviço continua usando ela)
        if (pecaServico[i] >= 0) {
            System.out.println("Essa peca faz parte de um servico cadastrado e nao pode ser excluida.");
            System.out.println("Quando ela chegar, marque como recebida.");
            return;
        }

        mostrarPeca(i, true);
        System.out.print("\nTem certeza que deseja excluir? (S/N): ");
        String resposta = sc.nextLine();

        if (!resposta.equalsIgnoreCase("S")) {
            System.out.println("Exclusao cancelada.");
            return;
        }

        int atendimento = pecaAtendimento[i];

        // puxa todas as peças seguintes uma posição pra trás, tapando o buraco
        for (int j = i; j < totalPecas - 1; j++) {
            pecaNome[j] = pecaNome[j + 1];
            pecaQuantidade[j] = pecaQuantidade[j + 1];
            pecaValor[j] = pecaValor[j + 1];
            pecaFornecedor[j] = pecaFornecedor[j + 1];
            pecaPrevisao[j] = pecaPrevisao[j + 1];
            pecaAtendimento[j] = pecaAtendimento[j + 1];
            pecaSituacao[j] = pecaSituacao[j + 1];
            pecaServico[j] = pecaServico[j + 1];
            pecaPosicao[j] = pecaPosicao[j + 1];
        }

        totalPecas--;
        System.out.println("Peca excluida!");

        liberarAtendimento(atendimento);
    }

    // ==================== AUXILIARES ====================

    // diz se o atendimento ainda tem alguma peça pendente
    static boolean temPendente(int atendimento) {

        for (int i = 0; i < totalPecas; i++) {
            if (pecaAtendimento[i] == atendimento && pecaSituacao[i].equals("Pendente")) {
                return true;
            }
        }

        return false;
    }

    // se o atendimento estava esperando peça e não tem mais nenhuma pendente, volta pra manutenção
    static void liberarAtendimento(int atendimento) {

        if (!temPendente(atendimento) && menu.status[atendimento - 1].equals("Aguardando peca")) {
            menu.status[atendimento - 1] = "Em manutencao";
            System.out.println("O atendimento " + atendimento + " voltou para: Em manutencao");
        }
    }

    // avisa o chefe quando tem peça pendente sem previsão de chegada
    // (as solicitações dos funcionários chegam assim)
    static void avisarSemPrevisao() {

        int quantidade = 0;

        for (int i = 0; i < totalPecas; i++) {
            if (pecaSituacao[i].equals("Pendente") && pecaPrevisao[i].equals("A definir")) {
                quantidade++;
            }
        }

        if (quantidade > 0) {
            System.out.println("\n>>> ATENCAO: " + quantidade + " peca(s) pendente(s) sem previsao de chegada. Use a opcao 5 para informar.");
        }
    }
}
