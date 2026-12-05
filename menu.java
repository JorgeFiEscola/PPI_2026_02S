import java.util.Scanner;

public class menu {

    // Os dados ficam guardados enquanto o programa estiver aberto.
    // CLIENTES
    static String[] nomes = new String[100];
    static String[] telefones = new String[100];
    static String[] enderecos = new String[100];
    static int totalClientes = 0;

    // ATENDIMENTOS
    static String[] placasAtendimento = new String[100];
    static String[] datas = new String[100];
    static String[] problemas = new String[100];
    static String[] status = new String[100];
    static int totalAtendimentos = 0;
    static String statusInicial = "Aguardando";

    // SERVICOS
    static final int MAX_SERVICOS = 100;
    static final int MAX_PECAS = 10;
    static String[] descricaoServicos = new String[MAX_SERVICOS];
    static double[] maoObra = new double[MAX_SERVICOS];
    static int[] numeroAtendimento = new int[MAX_SERVICOS];
    static double[] totalServico = new double[MAX_SERVICOS];
    static String[] funcionariosServicos = new String[MAX_SERVICOS]; // Funcionario responsavel pelo servico
    static String[][] descricaoPeca = new String[MAX_SERVICOS][MAX_PECAS];
    static double[][] valorPeca = new double[MAX_SERVICOS][MAX_PECAS];
    static String[][] statusPeca = new String[MAX_SERVICOS][MAX_PECAS];
    static int[] quantidadePecas = new int[MAX_SERVICOS];
    static int quantidadeServicos = 0;

    // VEICULOS
    static String[] placasVeiculo = new String[100];
    static String[] marcas = new String[100];
    static String[] modelos = new String[100];
    static int[] anos = new int[100];
    static int[] quilometragens = new int[100];
    static String[] donos = new String[100];
    static int totalVeiculos = 0;

    // FUNCIONARIOS - dados guardados em vetores, como no cadastro de clientes
    static String[] nomesFuncionarios = new String[100];
    static String[] telefonesFuncionarios = new String[100];
    static String[] cargosFuncionarios = new String[100];
    static String[] situacoesFuncionarios = new String[100];
    static int totalFuncionarios = 0;
    static String funcionarioLogado = ""; // Nome do funcionario autenticado

    // GERENCIAMENTO DE PECAS
    static final int LIMITE = MAX_SERVICOS * MAX_PECAS + 100;
    static final String PREVISAO_PADRAO = "A definir";
    static int totalPecas = 0;
    static String[] pecaNome = new String[LIMITE];
    static int[] pecaQuantidade = new int[LIMITE];
    static double[] pecaValor = new double[LIMITE];
    static String[] pecaFornecedor = new String[LIMITE];
    static String[] pecaPrevisao = new String[LIMITE];
    static int[] pecaAtendimento = new int[LIMITE];
    static String[] pecaSituacao = new String[LIMITE];
    static int[] pecaServico = new int[LIMITE];
    static int[] pecaPosicao = new int[LIMITE];

    // OBSERVACOES DOS ATENDIMENTOS
    static String[][] observacoes = new String[100][10];
    static int[] totalObservacoes = new int[100];

    public static void main(String[] args) {
        Scanner usuario = new Scanner(System.in);
        int tipoUsuario = 0;

        while (tipoUsuario != 1 && tipoUsuario != 2) {
            System.out.println("Digite 1 para Administrador ou 2 para Funcionario:");
            tipoUsuario = lerInt(usuario);
            if (tipoUsuario != 1 && tipoUsuario != 2) {
                System.out.println("Opcao invalida! Tente novamente.\n");
            }
        }

        boolean loginSucesso = false;
        String nome = "";
        while (!loginSucesso) {
            System.out.println("Digite suas credenciais para confirmacao.\n");
            System.out.print("Digite seu nome: ");
            nome = usuario.nextLine();
            System.out.print("Digite seu CPF: ");
            String cpf = usuario.nextLine();

            if ((tipoUsuario == 1 && nome.equals("Guto") && cpf.equals("12345")) ||
                (tipoUsuario == 2 && nome.equals("Adilson") && cpf.equals("12345"))) {
                loginSucesso = true;
            } else {
                System.out.println("\nCredenciais incorretas! Tente novamente.\n");
            }
        }

        if (tipoUsuario == 1) {
            System.out.println("\nPainel do Administrador " + nome + "!\n");
            menuAdministrador(usuario);
        } else {
            System.out.println("\nPainel do Funcionario " + nome + "!\n");
            funcionarioLogado = nome;
            menuFuncionario(usuario);
        }
        usuario.close();
    }

    // Evita erro se alguem digitar texto em vez de um numero inteiro.
    public static int lerInt(Scanner sc) {
        while (true) {
            String entrada = sc.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.print("Digite um numero inteiro valido: ");
            }
        }
    }

    public static double lerDouble(Scanner sc) {
        while (true) {
            String entrada = sc.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.print("Digite um valor valido: ");
            }
        }
    }

    public static void menuAdministrador(Scanner usuario) {
        boolean sair = false;
        while (!sair) {
            System.out.println("\n--Menu do Adm--\n");
            System.out.println("1. Visao geral da oficina");
            System.out.println("2. Gerenciar atendimentos");
            System.out.println("3. Gerenciar Clientes");
            System.out.println("4. Gerenciar Veiculos");
            System.out.println("5. Gerenciar Funcionarios");
            System.out.println("6. Gerenciar servicos e orcamentos");
            System.out.println("7. Gerenciar pecas");
            System.out.println("8. Historico e relatorios");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opcao: ");
            int opcao = lerInt(usuario);
            System.out.println();

            if (opcao == 1) {
                visaoGeralAdministrador();
            } else if (opcao == 2) {
                menuAtendimentos(usuario); 
            } else if (opcao == 3) {
                menuClientes(usuario); 
            } else if (opcao == 4) {
                menuVeiculos(usuario); 
            } else if (opcao == 5) {
                menuFuncionarios(usuario);
            } else if (opcao == 6) {
                menuServicos(usuario); 
            } else if (opcao == 7) {
                menuPecas(usuario);
            } else if (opcao == 8) {
                menuRelatorios(usuario);
            } else if (opcao == 0) {
                sair = true;
                System.out.println("Saindo do painel do Administrador...");
            } else {
                System.out.println("Opcao invalida!");
            }
        }
    }

    // ==================== VISAO GERAL - OPCAO 1 DO ADMIN ====================
    // Mostra os dados cadastrados, sem usar numeros inventados.
    public static void visaoGeralAdministrador() {
        int veiculosNaOficina = 0;
        int emAndamento = 0;
        int concluidos = 0;
        int prontos = 0;
        int atrasadosSinalizados = 0;
        int aprovacoesSinalizadas = 0;
        int servicosSemPecas = 0;
        int pecasIndisponiveis = 0;

        for (int i = 0; i < totalAtendimentos; i++) {
            String situacao = status[i] == null ? "" : status[i].toLowerCase(java.util.Locale.ROOT);
            boolean entregue = situacao.contains("entregue");
            boolean cancelado = situacao.contains("cancelad");
            boolean concluido = entregue || situacao.contains("conclu") || situacao.contains("finaliz");
            boolean pronto = situacao.contains("pronto") || situacao.contains("retirada");

            if (concluido) {
                concluidos++;
            } else if (pronto) {
                prontos++;
            } else if (!cancelado) {
                emAndamento++;
            }
            if (situacao.contains("atrasad")) atrasadosSinalizados++;
            if (situacao.contains("aguardando aprova")) aprovacoesSinalizadas++;

            // Conta cada placa uma unica vez nos atendimentos nao entregues/cancelados.
            if (!entregue && !cancelado && placasAtendimento[i] != null) {
                boolean placaJaContada = false;
                for (int j = 0; j < i; j++) {
                    String situacaoAnterior = status[j] == null ? "" : status[j].toLowerCase(java.util.Locale.ROOT);
                    if (!situacaoAnterior.contains("entregue") && !situacaoAnterior.contains("cancelad")
                            && placasAtendimento[i].equalsIgnoreCase(placasAtendimento[j])) {
                        placaJaContada = true;
                        break;
                    }
                }
                if (!placaJaContada) veiculosNaOficina++;
            }
        }

        for (int i = 0; i < quantidadeServicos; i++) {
            boolean faltaPeca = false;
            for (int p = 0; p < quantidadePecas[i]; p++) {
                if ("Aguardando".equalsIgnoreCase(statusPeca[i][p])) {

                    faltaPeca = true;
                }
            }
            if (faltaPeca) servicosSemPecas++;
        }

        for (int i = 0; i < totalPecas; i++) {
            if ("Pendente".equals(pecaSituacao[i])) pecasIndisponiveis++;
        }
        System.out.println("\n======================================");
        System.out.println(" DALLCAR - VISAO GERAL");
        System.out.println("======================================");

        System.out.println("\n--- RESUMO DA OFICINA ---");
        System.out.println("Veiculos na oficina: " + veiculosNaOficina);
        System.out.println("Atendimentos em andamento: " + emAndamento);
        System.out.println("Atendimentos concluidos: " + concluidos);
        System.out.println("Atendimentos sinalizados como atrasados: " + atrasadosSinalizados);
        System.out.println("Prontos para retirada: " + prontos);
       

        System.out.println("\n--- ALERTAS IMPORTANTES ---");
        boolean temAlerta = false;
        if (atrasadosSinalizados > 0) {
            System.out.println("[!] " + atrasadosSinalizados + " atendimento(s) sinalizado(s) como atrasado(s).");
            temAlerta = true;
        }
        if (aprovacoesSinalizadas > 0) {
            System.out.println("[!] " + aprovacoesSinalizadas + " atendimento(s) aguardando aprovacao.");
            temAlerta = true;
        }
        if (servicosSemPecas > 0) {
            System.out.println("[!] " + servicosSemPecas + " servico(s) com falta de pecas.");
            temAlerta = true;
        }
        if (!temAlerta) System.out.println("Nenhum alerta identificado nos registros atuais.");

        System.out.println("\n--- ATENDIMENTOS PRIORITARIOS ---");
        int prioritarios = 0;
        for (int i = 0; i < totalAtendimentos && prioritarios < 3; i++) {
            String situacao = status[i] == null ? "" : status[i].toLowerCase(java.util.Locale.ROOT);
            boolean faltaPeca = temPendente(i + 1);
            for (int j = 0; j < quantidadeServicos; j++) {
                if (numeroAtendimento[j] == i + 1) {
                    for (int p = 0; p < quantidadePecas[j]; p++) {
                        if ("Aguardando".equalsIgnoreCase(statusPeca[j][p])) faltaPeca = true;
                    }
                }
            }
            if (situacao.contains("atrasad") || situacao.contains("prioridade")
                    || situacao.contains("aguardando aprova") || faltaPeca) {
                String motivo = situacao.contains("atrasad") ? "ATRASADO"
                        : faltaPeca ? "AGUARDANDO PECA"
                        : situacao.contains("aguardando aprova") ? "AGUARDANDO APROVACAO" : "PRIORIDADE";
                System.out.println(placasAtendimento[i] + " - " + problemas[i] + " - " + motivo);
                prioritarios++;
            }
        }
        if (prioritarios == 0) System.out.println("Nenhum atendimento prioritario identificado.");

        System.out.println("\n--- PROXIMAS ENTREGAS ---");
        System.out.println("Sem previsoes cadastradas (o sistema ainda nao possui data prevista de entrega).");

        System.out.println("\n--- CONTROLE DE PECAS ---");
        System.out.println("Pecas aguardando disponibilidade: " + pecasIndisponiveis);
        System.out.println("Pecas recebidas hoje: nao disponivel (sem registro de recebimento).");
        System.out.println("Pecas com entrega atrasada: nao disponivel (sem prazo da peca).");

        System.out.println("\n--- ORCAMENTOS ---");
        System.out.println("Atendimentos sinalizados como aguardando aprovacao: " + aprovacoesSinalizadas);
        System.out.println("Aprovados / recusados: nao disponivel (sem controle de aprovacao).");

        System.out.println("\n--- FUNCIONARIOS ---");
        boolean algumFuncionario = false;
        for (int i = 0; i < totalFuncionarios; i++) {
            int ativos = contarServicosAtivos(nomesFuncionarios[i]);
            System.out.println(nomesFuncionarios[i] + " - " + ativos + " servico(s) ativo(s)");
            algumFuncionario = true;
        }
        // Inclui os responsaveis dos servicos ainda nao cadastrados no menu Funcionarios.
        for (int i = 0; i < quantidadeServicos; i++) {
            String responsavel = funcionariosServicos[i];
            if (responsavel == null || responsavel.isBlank()) continue;
            boolean listado = false;
            for (int f = 0; f < totalFuncionarios; f++) {
                if (responsavel.equalsIgnoreCase(nomesFuncionarios[f])) listado = true;
            }
            for (int j = 0; j < i; j++) {
                if (responsavel.equalsIgnoreCase(funcionariosServicos[j])) listado = true;
            }
            if (!listado) {
                System.out.println(responsavel + " - " + contarServicosAtivos(responsavel) + " servico(s) ativo(s)");
                algumFuncionario = true;
            }
        }
        if (!algumFuncionario) System.out.println("Nenhum funcionario ou responsavel registrado.");

        System.out.println("\n--- AGENDA DO DIA ---");
        System.out.println("Agenda ainda nao cadastrada neste sistema.");

        System.out.println("\n--- MOVIMENTACOES RECENTES ---");
        if (totalAtendimentos == 0 && quantidadeServicos == 0) {
            System.out.println("Nenhum atendimento ou servico registrado.");
        } else {
            // Ultimos cadastros em cada categoria; nao e um log cronologico completo.
            if (totalAtendimentos > 0) {
                int a = totalAtendimentos - 1;
                System.out.println("Ultimo atendimento: " + placasAtendimento[a] + " - " + problemas[a]);
            }
            if (quantidadeServicos > 0) {
                int s = quantidadeServicos - 1;
                System.out.println("Ultimo servico: " + descricaoServicos[s]
                        + " (atendimento " + numeroAtendimento[s] + ")");
            }
        }

        System.out.println("\n--- DESEMPENHO DO MES ---");
        System.out.println("Atendimentos concluidos no mes: nao disponivel (sem data de conclusao).");
        System.out.println("Media de tempo por atendimento: nao disponivel (sem data de conclusao).");
        System.out.println("======================================");
    }

    public static int contarServicosAtivos(String nomeFuncionario) {
        int total = 0;
        for (int i = 0; i < quantidadeServicos; i++) {
            if (funcionariosServicos[i] != null
                    && funcionariosServicos[i].equalsIgnoreCase(nomeFuncionario)) {
                int posicaoAtendimento = numeroAtendimento[i] - 1;
                if (posicaoAtendimento >= 0 && posicaoAtendimento < totalAtendimentos) {
                    String situacao = status[posicaoAtendimento] == null
                            ? "" : status[posicaoAtendimento].toLowerCase(java.util.Locale.ROOT);
                    if (!situacao.contains("entregue") && !situacao.contains("conclu")
                            && !situacao.contains("finaliz") && !situacao.contains("cancelad")) {
                        total++;
                    }
                }
            }
        }
        return total;
    }

    public static void menuFuncionario(Scanner usuario) {
        boolean sair = false;
        while (!sair) {
            System.out.println("\n--Menu do Funcionario--\n");
            System.out.println("1. Meu painel");
            System.out.println("2. Meus servicos");
            System.out.println("3. Atendimentos");
            System.out.println("4. Meu historico");
            System.out.println("5. Meu perfil");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opcao: ");
            int opcao = lerInt(usuario);

            if (opcao == 1) {
                System.out.println("Voce esta em seu painel");
            } else if (opcao == 2) {
                              System.out.println("CADE OSSS CODIGOSSSSSSSSSSSSSSSSSSSSSSSSS");


            } else if (opcao == 3) {
                menuAtendimentosFuncionario(usuario);
            } else if (opcao == 4) {
                historicoFuncionario(funcionarioLogado);
            } else if (opcao == 5) {
                System.out.println("Aqui esta seu perfil");
            } else if (opcao == 0) {
                sair = true;
                System.out.println("Programa encerrado com sucesso. Ate logo!");
            } else {
                System.out.println("Opcao invalida!");
            }
        }
    }


    // ==================== ATENDIMENTOS DO FUNCIONARIO ====================
    static void menuAtendimentosFuncionario(Scanner sc) {
        int opcao;
        do {
            System.out.println("\n=== ATENDIMENTOS - FUNCIONARIO ===");
            System.out.println("1 - Listar atendimentos");
            System.out.println("2 - Consultar detalhes");
            System.out.println("3 - Buscar por placa");
            System.out.println("4 - Atualizar status");
            System.out.println("5 - Registrar observacao");
            System.out.println("6 - Solicitar peca");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = lerInt(sc);
            if (opcao == 1) listarAtendimentos();
            else if (opcao == 2) consultarDetalhes(sc);
            else if (opcao == 3) buscarPorPlaca(sc);
            else if (opcao == 4) atualizarStatus(sc);
            else if (opcao == 5) registrarObservacao(sc);
            else if (opcao == 6) solicitarPeca(sc);
            else if (opcao != 0) System.out.println("Opcao invalida!");
        } while (opcao != 0);
    }

    static void listarAtendimentos() {
        if (totalAtendimentos == 0) {
            System.out.println("Nenhum atendimento registrado!");
        } else {
            for (int i = 0; i < totalAtendimentos; i++) {
                mostrarResumo(i);
            }
        }
    }

    // Mostra os dados principais de um atendimento.
    static void mostrarResumo(int i) {
        System.out.println("\nAtendimento " + (i + 1));
        System.out.println("Placa: " + placasAtendimento[i]);
        System.out.println("Data de entrada: " + datas[i]);
        System.out.println("Problema relatado: " + problemas[i]);
        System.out.println("Status: " + status[i]);
    }

    static void consultarDetalhes(Scanner sc) {
        int numero = pedirAtendimento(sc);
        if (numero == 0) return;
        int i = numero - 1;
        mostrarResumo(i);
        boolean achouVeiculo = false;
        for (int v = 0; v < totalVeiculos; v++) {
            if (placasVeiculo[v].equalsIgnoreCase(placasAtendimento[i])) {
                System.out.println("\n-- Veiculo --");
                System.out.println("Marca: " + marcas[v]);
                System.out.println("Modelo: " + modelos[v]);
                System.out.println("Ano: " + anos[v]);
                System.out.println("Quilometragem: " + quilometragens[v]);
                System.out.println("Cliente: " + donos[v]);
                achouVeiculo = true;
            }
        }
        if (!achouVeiculo) System.out.println("\nVeiculo nao encontrado no cadastro de veiculos.");
        System.out.println("\n-- Servicos --");
        boolean achouServico = false;
        for (int s = 0; s < quantidadeServicos; s++) {
            if (numeroAtendimento[s] == numero) {
                System.out.println("Servico: " + descricaoServicos[s]);
                achouServico = true;
            }
        }
        if (!achouServico) System.out.println("Nenhum servico cadastrado.");
        System.out.println("\n-- Pecas --");
        listarPecasDoAtendimento(numero, false);
        System.out.println("\n-- Observacoes --");
        if (totalObservacoes[i] == 0) {
            System.out.println("Nenhuma observacao registrada.");
        } else {
            for (int o = 0; o < totalObservacoes[i]; o++) {
                System.out.println((o + 1) + " - " + observacoes[i][o]);
            }
        }
    }

    static void buscarPorPlaca(Scanner sc) {
        System.out.print("Digite a placa do veiculo: ");
        String placa = sc.nextLine().trim();
        boolean encontrou = false;
        for (int i = 0; i < totalAtendimentos; i++) {
            if (placasAtendimento[i].equalsIgnoreCase(placa)) {
                mostrarResumo(i);
                encontrou = true;
            }
        }
        if (!encontrou) System.out.println("Nenhum atendimento encontrado para essa placa!");
    }

    static void atualizarStatus(Scanner sc) {
        int numero = pedirAtendimento(sc);
        if (numero == 0) return;
        int i = numero - 1;
        if (status[i].equals("Entregue")) {
            System.out.println("Atendimento ja entregue. So o chefe pode alterar.");
            return;
        }
        if (temPendente(numero)) {
            System.out.println("Esse atendimento tem peca pendente. O status volta sozinho quando o chefe marcar a peca como recebida.");
            return;
        }
        System.out.println("Status atual: " + status[i]);
        System.out.println("1 - Em manutencao");
        System.out.println("2 - Em teste");
        System.out.println("3 - Pronto para entrega");
        System.out.println("0 - Cancelar");
        System.out.print("Escolha: ");
        int opcao = lerInt(sc);
        if (opcao == 1) status[i] = "Em manutencao";
        else if (opcao == 2) status[i] = "Em teste";
        else if (opcao == 3) status[i] = "Pronto para entrega";
        else if (opcao == 0) { System.out.println("Alteracao cancelada."); return; }
        else { System.out.println("Opcao invalida!"); return; }
        System.out.println("Status atualizado para: " + status[i]);
    }

    static void registrarObservacao(Scanner sc) {
        int numero = pedirAtendimento(sc);
        if (numero == 0) return;
        int i = numero - 1;
        if (totalObservacoes[i] >= 10) {
            System.out.println("Limite de observacoes desse atendimento atingido!");
            return;
        }
        System.out.print("Observacao: ");
        String texto = sc.nextLine();
        if (texto.isBlank()) {
            System.out.println("Observacao vazia. Nada foi salvo.");
            return;
        }
        observacoes[i][totalObservacoes[i]] = texto;
        totalObservacoes[i]++;
        System.out.println("Observacao registrada!");
    }

    static void solicitarPeca(Scanner sc) {
        int numero = pedirAtendimento(sc);
        if (numero == 0) return;
        solicitarPeca(sc, numero);
    }

    static int pedirAtendimento(Scanner sc) {
        if (totalAtendimentos == 0) {
            System.out.println("Nenhum atendimento registrado!");
            return 0;
        }
        System.out.print("Numero do atendimento: ");
        int numero = lerInt(sc);
        if (numero < 1 || numero > totalAtendimentos) {
            System.out.println("Atendimento nao existe!");
            return 0;
        }
        return numero;
    }

    // ==================== CLIENTES ====================
    public static void menuClientes(Scanner sc) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== CLIENTES - OFICINA ===");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Buscar cliente");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = lerInt(sc);

            if (opcao == 1) {
                if (totalClientes < 100) {
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();
                    System.out.print("Endereco: ");
                    String endereco = sc.nextLine();
                    if (nome.isBlank() || telefone.isBlank() || endereco.isBlank()) {
                        System.out.println("Preencha todos os campos!");
                    } else {
                        nomes[totalClientes] = nome;
                        telefones[totalClientes] = telefone;
                        enderecos[totalClientes] = endereco;
                        totalClientes++;
                        System.out.println("Cliente cadastrado!");
                    }
                } else {
                    System.out.println("Limite de clientes atingido!");
                }
            } else if (opcao == 2) {
                if (totalClientes == 0) {
                    System.out.println("Nenhum cliente cadastrado!");
                } else {
                    for (int i = 0; i < totalClientes; i++) {
                        System.out.println("\nCliente " + (i + 1));
                        System.out.println("Nome: " + nomes[i]);
                        System.out.println("Telefone: " + telefones[i]);
                        System.out.println("Endereco: " + enderecos[i]);
                    }
                }
            } else if (opcao == 3) {
                System.out.print("Digite o nome: ");
                String busca = sc.nextLine();
                boolean encontrado = false;
                for (int i = 0; i < totalClientes; i++) {
                    if (nomes[i].equalsIgnoreCase(busca)) {
                        System.out.println("Nome: " + nomes[i]);
                        System.out.println("Telefone: " + telefones[i]);
                        System.out.println("Endereco: " + enderecos[i]);
                        encontrado = true;
                    }
                }
                if (!encontrado) {
                    System.out.println("Cliente nao encontrado!");
                }
            } else if (opcao == 0) {
                System.out.println("Voltando ao menu...");
            } else {
                System.out.println("Opcao invalida!");
            }
        }
    }

    // ==================== ATENDIMENTOS ====================
    public static void registrarAtendimento(Scanner sc) {
        if (totalAtendimentos < 100) {
            System.out.print("Placa do veiculo: ");
            String placa = sc.nextLine();
            System.out.print("Data de entrada (dd/mm/aaaa): ");
            String data = sc.nextLine();
            System.out.print("Problema relatado: ");
            String problema = sc.nextLine();
            if (placa.isBlank() || data.isBlank() || problema.isBlank()) {
                System.out.println("Preencha todos os campos!");
            } else {
                placasAtendimento[totalAtendimentos] = placa;
                datas[totalAtendimentos] = data;
                problemas[totalAtendimentos] = problema;
                status[totalAtendimentos] = statusInicial;
                totalAtendimentos++;
                System.out.println("Atendimento numero " + totalAtendimentos + " registrado!");
            }
        } else {
            System.out.println("Limite de atendimentos atingido!");
        }
    }

    public static void consultarAtendimentos() {
        if (totalAtendimentos == 0) {
            System.out.println("Nenhum atendimento registrado!");
        } else {
            for (int i = 0; i < totalAtendimentos; i++) {
                System.out.println("\nAtendimento " + (i + 1));
                System.out.println("Placa: " + placasAtendimento[i]);
                System.out.println("Data de entrada: " + datas[i]);
                System.out.println("Problema relatado: " + problemas[i]);
                System.out.println("Status: " + status[i]);
                listarPecasDoAtendimento(i + 1, true);
            }
        }
    }

    public static void menuAtendimentos(Scanner sc) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== GERENCIAR ATENDIMENTOS ===");
            System.out.println("1 - Registrar atendimento");
            System.out.println("2 - Consultar atendimentos");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = lerInt(sc);
            if (opcao == 1) {
                registrarAtendimento(sc);
            } else if (opcao == 2) {
                consultarAtendimentos();
            } else if (opcao == 0) {
                System.out.println("Voltando ao menu...");
            } else {
                System.out.println("Opcao invalida!");
            }
        }
    }

    // ==================== SERVICOS ====================
    public static void menuServicos(Scanner tec) {
        int opcao;
        do {
            System.out.println("\n=== SERVICOS DALL CAR ===");
            System.out.println("1 - Cadastrar servicos");
            System.out.println("2 - Consultar atendimento");
            System.out.println("0 - Voltar");
            System.out.print("Opcao: ");
            opcao = lerInt(tec);

            switch (opcao) {
                case 1:
                    if (quantidadeServicos < MAX_SERVICOS) {
                        int posicao = quantidadeServicos;
                        System.out.print("N do atendimento: ");
                        int numero = lerInt(tec);
                        if (numero < 1 || numero > totalAtendimentos) {
                            System.out.println("Atendimento nao existe. Registre o atendimento primeiro.");
                            break;
                        }
                        if ("Entregue".equals(status[numero - 1])) {
                            System.out.println("Atendimento ja entregue.");
                            break;
                        }
                        numeroAtendimento[posicao] = numero;
                        System.out.print("Descricao do servico: ");
                        String descricao = tec.nextLine();
                        if (descricao.isBlank()) {
                            System.out.println("Descricao obrigatoria. Cadastro cancelado.");
                            break;
                        }
                        descricaoServicos[posicao] = descricao;
                        System.out.print("Valor da mao de obra: R$ ");
                        double valorMaoObra = lerDouble(tec);
                        if (valorMaoObra < 0 || !Double.isFinite(valorMaoObra)) {
                            System.out.println("Valor invalido. Cadastro cancelado.");
                            break;
                        }
                        maoObra[posicao] = valorMaoObra;
                        System.out.print("Quantidade de pecas (0 a 10): ");
                        int qtd = lerInt(tec);
                        if (qtd < 0 || qtd > MAX_PECAS) {
                            System.out.println("Quantidade invalida. Cadastro cancelado.");
                            break;
                        }
                        if (totalPecas + qtd > LIMITE) {
                            System.out.println("Limite de pecas atingido!");
                            break;
                        }
                        quantidadePecas[posicao] = qtd;
                        double somaPecas = 0;
                        boolean cadastroValido = true;
                        for (int p = 0; p < qtd; p++) {
                            System.out.println("\nPeca " + (p + 1));
                            System.out.print("Descricao: ");
                            descricaoPeca[posicao][p] = tec.nextLine();
                            System.out.print("Valor: R$ ");
                            valorPeca[posicao][p] = lerDouble(tec);
                            if (descricaoPeca[posicao][p].isBlank() ||
                                valorPeca[posicao][p] < 0 || !Double.isFinite(valorPeca[posicao][p])) {
                                System.out.println("Dados da peca invalidos. Cadastro cancelado.");
                                cadastroValido = false;
                                break;
                            }
                            System.out.print("A peca esta disponivel? (S/N): ");
                            String resposta = tec.nextLine();
                            if (resposta.equalsIgnoreCase("S")) {
                                statusPeca[posicao][p] = "Disponivel";
                            } else {
                                statusPeca[posicao][p] = "Aguardando";
                            }
                            somaPecas += valorPeca[posicao][p];
                        }
                        if (!cadastroValido) {
                            break;
                        }
                        // Define o responsavel pelo servico.
                        // No painel do funcionario, usa automaticamente quem fez login.
                        String responsavel;
                        if (!funcionarioLogado.isBlank()) {
                            responsavel = funcionarioLogado;
                        } else {
                            System.out.print("Funcionario responsavel pelo servico: ");
                            responsavel = tec.nextLine().trim();
                            if (responsavel.isBlank()) {
                                System.out.println("Funcionario obrigatorio. Cadastro cancelado.");
                                break;
                            }
                        }
                        funcionariosServicos[posicao] = responsavel;
                        totalServico[posicao] = maoObra[posicao] + somaPecas;
                        quantidadeServicos++;
                        for (int p = 0; p < qtd; p++) {
                            registrarPecaDoServico(descricaoPeca[posicao][p], valorPeca[posicao][p],
                                    "Disponivel".equals(statusPeca[posicao][p]), numero, posicao, p);
                        }
                        System.out.println("\nServico cadastrado!");
                        System.out.printf("Total do servico: R$ %.2f%n", totalServico[posicao]);
                    } else {
                        System.out.println("Limite de servicos atingido!");
                    }
                    break;

                case 2:
                    System.out.print("Numero do atendimento para consultar: ");
                    int atendimentoBusca = lerInt(tec);
                    boolean encontrou = false;
                    double totalAtendimento = 0;
                    for (int i = 0; i < quantidadeServicos; i++) {
                        if (numeroAtendimento[i] == atendimentoBusca) {
                            encontrou = true;
                            System.out.println("\nServico: " + descricaoServicos[i]);
                            System.out.println("Funcionario responsavel: " + funcionariosServicos[i]);
                            System.out.printf("Mao de obra: R$ %.2f%n", maoObra[i]);
                            for (int p = 0; p < quantidadePecas[i]; p++) {
                                System.out.println("Peca: " + descricaoPeca[i][p]);
                                System.out.printf("Valor: R$ %.2f%n", valorPeca[i][p]);
                                System.out.println("Situacao: " + statusPeca[i][p]);
                            }
                            System.out.printf("Total do servico: R$ %.2f%n", totalServico[i]);
                            totalAtendimento += totalServico[i];
                        }
                    }
                    if (encontrou) {
                        System.out.printf("\nTotal do atendimento: R$ %.2f%n", totalAtendimento);
                    } else {
                        System.out.println("Nenhum servico encontrado para esse atendimento.");
                    }
                    break;

                case 0:
                    System.out.println("Voltando ao menu...");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    // ==================== HISTORICO DO FUNCIONARIO ====================
    public static void historicoFuncionario(String nomeFuncionario) {
        boolean encontrado = false;

        System.out.println("\n=== MEU HISTORICO ===");
        System.out.println("Funcionario: " + nomeFuncionario);

        for (int i = 0; i < quantidadeServicos; i++) {
            if (funcionariosServicos[i] != null &&
                    funcionariosServicos[i].equalsIgnoreCase(nomeFuncionario)) {

                int atendimento = numeroAtendimento[i];
                int posicao = atendimento - 1;

                // Evita consultar uma posicao de atendimento inexistente.
                if (posicao < 0 || posicao >= totalAtendimentos) {
                    continue;
                }

                encontrado = true;

                System.out.println("\n----------------------------");
                System.out.println("Servico: " + descricaoServicos[i]);
                System.out.println("Atendimento: " + atendimento);
                System.out.println("Data: " + datas[posicao]);
                System.out.println("Placa: " + placasAtendimento[posicao]);
                System.out.println("Problema: " + problemas[posicao]);
                System.out.println("Status: " + status[posicao]);
                System.out.printf("Valor do servico: R$ %.2f%n", totalServico[i]);

                for (int v = 0; v < totalVeiculos; v++) {
                    if (placasVeiculo[v] != null &&
                            placasVeiculo[v].equalsIgnoreCase(placasAtendimento[posicao])) {
                        System.out.println("Veiculo: " + marcas[v] + " " + modelos[v]);
                        System.out.println("Ano: " + anos[v]);
                        break;
                    }
                }
            }
        }

        if (!encontrado) {
            System.out.println("\nNenhum servico encontrado para este funcionario.");
        }

        System.out.println("----------------------------");
    }

    // ==================== VEICULOS  ADM ====================
    public static void menuVeiculos(Scanner enter) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== VEICULOS - OFICINA ===");
            System.out.println("1 - Consultar veiculos");
            System.out.println("2 - Cadastrar veiculo");
            System.out.println("0 - Voltar");
            System.out.print("Comando: ");
            opcao = lerInt(enter);

            if (opcao == 1) {
                if (totalVeiculos == 0) {
                    System.out.println("Nenhum veiculo cadastrado!");
                } else {
                    for (int i = 0; i < totalVeiculos; i++) {
                        System.out.println("\nVeiculo " + (i + 1));
                        System.out.println("Placa: " + placasVeiculo[i]);
                        System.out.println("Cliente: " + donos[i]);
                        System.out.println("Modelo: " + modelos[i]);
                        System.out.println("Marca: " + marcas[i]);
                        System.out.println("Ano: " + anos[i]);
                        System.out.println("Quilometragem: " + quilometragens[i]);
                    }
                }
            } else if (opcao == 2) {
                if (totalVeiculos >= 100) {
                    System.out.println("Limite de veiculos atingido!");
                    continue;
                }
                int i = totalVeiculos;
                System.out.print("Cadastre a placa do veiculo: ");
                String placa = enter.nextLine();
                System.out.print("Cadastre o modelo do veiculo: ");
                String modelo = enter.nextLine();
                System.out.print("Cadastre a marca do veiculo: ");
                String marca = enter.nextLine();
                System.out.print("Cadastre a quilometragem do veiculo: ");
                int km = lerInt(enter);
                System.out.print("Cadastre o ano do veiculo: ");
                int ano = lerInt(enter);
                while (ano < 1886 || ano > 9999) {
                    System.out.print("Ano invalido! Insira novamente: ");
                    ano = lerInt(enter);
                }
                System.out.print("Cadastre o dono do veiculo: ");
                String dono = enter.nextLine();

                if (placa.isBlank() || modelo.isBlank() || marca.isBlank() || dono.isBlank() || km < 0) {
                    System.out.println("Dados invalidos! Cadastro cancelado.");
                    continue;
                }
                // O dono deve existir no cadastro de clientes.
                boolean clienteExiste = false;
                for (int c = 0; c < totalClientes; c++) {
                    if (nomes[c].equalsIgnoreCase(dono)) {
                        dono = nomes[c];
                        clienteExiste = true;
                        break;
                    }
                }
                if (!clienteExiste) {
                    System.out.println("Cliente nao cadastrado! Cadastre-o no menu Clientes primeiro.");
                    continue;
                }
                placasVeiculo[i] = placa;
                modelos[i] = modelo;
                marcas[i] = marca;
                quilometragens[i] = km;
                anos[i] = ano;
                donos[i] = dono;
                totalVeiculos++;
                System.out.println("Veiculo cadastrado!");
            } else if (opcao == 0) {
                System.out.println("Voltando ao menu...");
            } else {
                System.out.println("Opcao invalida!");
            }
        }
    }

    // ==================== FUNCIONARIOS - OPCAO 5 DO ADMIN ====================
    public static void menuFuncionarios(Scanner sc) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== GERENCIAR FUNCIONARIOS ===");
            System.out.println("1 - Cadastrar funcionario");
            System.out.println("2 - Listar funcionarios");
            System.out.println("3 - Buscar funcionario");
            System.out.println("4 - Alterar situacao do funcionario");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = lerInt(sc);

            if (opcao == 1) {
                if (totalFuncionarios < 100) {
                    System.out.print("Nome: ");
                    String nome = sc.nextLine().trim();
                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine().trim();
                    System.out.print("Cargo: ");
                    String cargo = sc.nextLine().trim();
                    if (nome.isBlank() || telefone.isBlank() || cargo.isBlank()) {
                        System.out.println("Preencha todos os campos!");
                    } else {
                        nomesFuncionarios[totalFuncionarios] = nome;
                        telefonesFuncionarios[totalFuncionarios] = telefone;
                        cargosFuncionarios[totalFuncionarios] = cargo;
                        situacoesFuncionarios[totalFuncionarios] = "Ativo";
                        totalFuncionarios++;
                        System.out.println("Funcionario cadastrado!");
                    }
                } else {
                    System.out.println("Limite de funcionarios atingido!");
                }
            } else if (opcao == 2) {
                if (totalFuncionarios == 0) {
                    System.out.println("Nenhum funcionario cadastrado!");
                } else {
                    for (int i = 0; i < totalFuncionarios; i++) {
                        System.out.println("\nFuncionario " + (i + 1));
                        System.out.println("Nome: " + nomesFuncionarios[i]);
                        System.out.println("Telefone: " + telefonesFuncionarios[i]);
                        System.out.println("Cargo: " + cargosFuncionarios[i]);
                        System.out.println("Situacao: " + situacoesFuncionarios[i]);
                    }
                }
            } else if (opcao == 3) {
                System.out.print("Digite o nome: ");
                String busca = sc.nextLine().trim();
                boolean encontrado = false;
                for (int i = 0; i < totalFuncionarios; i++) {
                    if (nomesFuncionarios[i].equalsIgnoreCase(busca)) {
                        System.out.println("\nFuncionario " + (i + 1));
                        System.out.println("Nome: " + nomesFuncionarios[i]);
                        System.out.println("Telefone: " + telefonesFuncionarios[i]);
                        System.out.println("Cargo: " + cargosFuncionarios[i]);
                        System.out.println("Situacao: " + situacoesFuncionarios[i]);
                        encontrado = true;
                    }
                }
                if (!encontrado) {
                    System.out.println("Funcionario nao encontrado!");
                }
            } else if (opcao == 4) {
                System.out.print("Numero do funcionario na lista: ");
                int numero = lerInt(sc);
                if (numero < 1 || numero > totalFuncionarios) {
                    System.out.println("Funcionario nao encontrado!");
                } else {
                    int i = numero - 1;
                    System.out.println("Funcionario: " + nomesFuncionarios[i]);
                    System.out.println("1 - Ativo");
                    System.out.println("2 - Inativo");
                    System.out.print("Escolha: ");
                    int situacao = lerInt(sc);
                    if (situacao == 1) {
                        situacoesFuncionarios[i] = "Ativo";
                        System.out.println("Situacao atualizada!");
                    } else if (situacao == 2) {
                        situacoesFuncionarios[i] = "Inativo";
                        System.out.println("Situacao atualizada!");
                    } else {
                        System.out.println("Opcao invalida!");
                    }
                }
            } else if (opcao == 0) {
                System.out.println("Voltando ao menu do administrador...");
            } else {
                System.out.println("Opcao invalida!");
            }
        }
    }

    // ==================== HISTORICO E RELATORIOS - OPCAO 8 ADM ====================
    public static void menuRelatorios(Scanner sc) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== HISTORICO E RELATORIOS ===");
            System.out.println("1 - Resumo geral da oficina");
            System.out.println("2 - Historico dos atendimentos");
            System.out.println("3 - Relatorio de servicos e valores");
            System.out.println("4 - Consultar historico por placa");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = lerInt(sc);

            if (opcao == 1) {
                int ativos = 0;
                for (int i = 0; i < totalFuncionarios; i++) {
                    if (situacoesFuncionarios[i].equals("Ativo")) {
                        ativos++;
                    }
                }
                double valorTotal = 0;
                for (int i = 0; i < quantidadeServicos; i++) {
                    valorTotal += totalServico[i];
                }
                System.out.println("\n=== RESUMO GERAL ===");
                System.out.println("Clientes cadastrados: " + totalClientes);
                System.out.println("Veiculos cadastrados: " + totalVeiculos);
                System.out.println("Funcionarios cadastrados: " + totalFuncionarios);
                System.out.println("Funcionarios ativos: " + ativos);
                System.out.println("Atendimentos registrados: " + totalAtendimentos);
                System.out.println("Servicos cadastrados: " + quantidadeServicos);
                System.out.printf("Soma dos servicos orcados: R$ %.2f%n", valorTotal);
           

            } else if (opcao == 2) {
                if (totalAtendimentos == 0) {
                    System.out.println("Nenhum atendimento registrado!");
                } else {
                    for (int i = 0; i < totalAtendimentos; i++) {
                        System.out.println("\nAtendimento " + (i + 1));
                        System.out.println("Placa: " + placasAtendimento[i]);
                        System.out.println("Data de entrada: " + datas[i]);
                        System.out.println("Problema: " + problemas[i]);
                        System.out.println("Situacao: " + status[i]);
                    }
                }

            } else if (opcao == 3) {
                if (quantidadeServicos == 0) {
                    System.out.println("Nenhum servico cadastrado!");
                } else {
                    double valorTotal = 0;
                    for (int i = 0; i < quantidadeServicos; i++) {
                        System.out.println("\nServico " + (i + 1));
                        System.out.println("Atendimento: " + numeroAtendimento[i]);
                        System.out.println("Descricao: " + descricaoServicos[i]);
                        System.out.printf("Mao de obra: R$ %.2f%n", maoObra[i]);
                        System.out.println("Quantidade de pecas: " + quantidadePecas[i]);
                        System.out.printf("Total do servico: R$ %.2f%n", totalServico[i]);
                        valorTotal += totalServico[i];
                    }
                    System.out.printf("\nTOTAL ORCADO: R$ %.2f%n", valorTotal);
                   
                }

            } else if (opcao == 4) {
                System.out.print("Digite a placa do veiculo: ");
                String placaBusca = sc.nextLine().trim();
                boolean encontrado = false;
                double valorTotal = 0;
                for (int i = 0; i < totalAtendimentos; i++) {
                    if (placasAtendimento[i].equalsIgnoreCase(placaBusca)) {
                        encontrado = true;
                        int numero = i + 1;
                        System.out.println("\nAtendimento " + numero);
                        System.out.println("Data: " + datas[i]);
                        System.out.println("Problema: " + problemas[i]);
                        System.out.println("Situacao: " + status[i]);
                        for (int j = 0; j < quantidadeServicos; j++) {
                            if (numeroAtendimento[j] == numero) {
                                System.out.println("Servico: " + descricaoServicos[j]);
                                System.out.printf("Valor: R$ %.2f%n", totalServico[j]);
                                valorTotal += totalServico[j];
                            }
                        }
                    }
                }
                if (encontrado) {
                    System.out.printf("Total orcado para a placa: R$ %.2f%n", valorTotal);
                } else {
                    System.out.println("Nenhum atendimento encontrado para esta placa!");
                }

            } else if (opcao == 0) {
                System.out.println("Voltando ao menu do administrador...");
            } else {
                System.out.println("Opcao invalida!");
            }
        }
    }


    public static void menuPecas(Scanner sc) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== GERENCIAR PECAS ===");
            avisarSemPrevisao();
            System.out.println("1 - Cadastrar peca");
            System.out.println("2 - Listar pecas");
            System.out.println("3 - Listar pendentes");
            System.out.println("4 - Buscar peca");
            System.out.println("5 - Alterar peca");
            System.out.println("6 - Marcar como recebida");
            System.out.println("7 - Excluir peca");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = lerInt(sc);
            switch (opcao) {
                case 1: cadastrarPeca(sc); break;
                case 2: listarPecas(true); break;
                case 3: listarPendentes(true); break;
                case 4: buscarPeca(sc); break;
                case 5: alterarPeca(sc); break;
                case 6: marcarRecebida(sc); break;
                case 7: excluirPeca(sc); break;
                case 0: System.out.println("Voltando ao menu..."); break;
                default: System.out.println("Opcao invalida!");
            }
        }
    }

    // ==================== CADASTRAR (CHEFE) ====================
    static void cadastrarPeca(Scanner sc) {

        if (totalPecas >= LIMITE) {
            System.out.println("Limite de pecas atingido!");
            return;
        }

        if (totalAtendimentos == 0) {
            System.out.println("Nenhum atendimento registrado. Registre o atendimento primeiro.");
            return;
        }

        System.out.print("Numero do atendimento que precisa da peca: ");
        int atendimento = lerInt(sc);

        // a peça tem que estar ligada a um atendimento que existe
        if (atendimento < 1 || atendimento > totalAtendimentos) {
            System.out.println("Atendimento nao existe. Registre o atendimento primeiro.");
            return;
        }

        if (status[atendimento - 1].equals("Entregue")) {
            System.out.println("Esse atendimento ja foi entregue.");
            return;
        }

        System.out.print("Nome da peca: ");
        String nome = sc.nextLine();
        System.out.print("Quantidade: ");
        int quantidade = lerInt(sc);
        System.out.print("Valor unitario R$ (0 se ainda nao souber): ");
        double valor = lerDouble(sc);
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
        if (atendimento < 1 || atendimento > totalAtendimentos) {
            System.out.println("Atendimento invalido!");
            return;
        }

        if (totalPecas >= LIMITE) {
            System.out.println("Limite de pecas atingido!");
            return;
        }

        if (status[atendimento - 1].equals("Entregue")) {
            System.out.println("Esse atendimento ja foi entregue.");
            return;
        }

        System.out.print("Nome da peca necessaria: ");
        String nome = sc.nextLine();
        System.out.print("Quantidade: ");
        int quantidade = lerInt(sc);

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
        status[atendimento - 1] = "Aguardando peca";
    }

    // ==================== PEÇAS DO CADASTRO DE SERVIÇOS ====================
    // O cadastro de serviços (java) chama este método para cada peça do serviço.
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

        if (status[atendimento - 1].equals("Entregue")) {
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
            String placa = placasAtendimento[pecaAtendimento[i] - 1];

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
        System.out.println("Atendimento: " + pecaAtendimento[i] + " (placa " + placasAtendimento[pecaAtendimento[i] - 1] + ")");
        if (pecaServico[i] >= 0) {
            System.out.println("Servico: " + descricaoServicos[pecaServico[i]]);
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
        int numero = lerInt(sc);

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
        int campo = lerInt(sc);

        if (campo == 1) {

            System.out.print("Nova quantidade: ");
            int quantidade = lerInt(sc);
            if (quantidade < 1) {
                System.out.println("Quantidade invalida!");
            } else {
                pecaQuantidade[i] = quantidade;
                atualizarValorPecaServico(i);
                System.out.println("Peca alterada!");
            }

        } else if (campo == 2) {

            System.out.print("Novo valor unitario R$: ");
            double valor = lerDouble(sc);
            if (valor < 0 || !Double.isFinite(valor)) {
                System.out.println("Valor invalido!");
            } else {
                pecaValor[i] = valor;
                atualizarValorPecaServico(i);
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
        int numero = lerInt(sc);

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
            statusPeca[pecaServico[i]][pecaPosicao[i]] = "Disponivel";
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
        int numero = lerInt(sc);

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

        if (!temPendente(atendimento) && status[atendimento - 1].equals("Aguardando peca")) {
            status[atendimento - 1] = "Em manutencao";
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

    static void atualizarValorPecaServico(int i) {
        int s = pecaServico[i];
        if (s >= 0) {
            valorPeca[s][pecaPosicao[i]] = pecaValor[i] * pecaQuantidade[i];
            totalServico[s] = maoObra[s];
            for (int p = 0; p < quantidadePecas[s]; p++) {
                totalServico[s] += valorPeca[s][p];
            }
        }
    }
}
