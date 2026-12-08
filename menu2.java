import java.util.Scanner;

public class menu2 {

    static String[] nomes = new String[100];
    static String[] telefones = new String[100];
    static String[] enderecos = new String[100];
    static int totalClientes = 0;

    static String[] placasAtendimento = new String[100];
    static String[] datas = new String[100];
    static String[] problemas = new String[100];
    static String[] status = new String[100];
    static int totalAtendimentos = 0;
    static String statusInicial = "Aguardando";

    static final int MAX_SERVICOS = 100;
    static final int MAX_PECAS = 10;
    static String[] descricaoServicos = new String[MAX_SERVICOS];
    static double[] maoObra = new double[MAX_SERVICOS];
    static int[] numeroAtendimento = new int[MAX_SERVICOS];
    static double[] totalServico = new double[MAX_SERVICOS];
    static String[] funcionariosServicos = new String[MAX_SERVICOS];
    static String[][] descricaoPeca = new String[MAX_SERVICOS][MAX_PECAS];
    static double[][] valorPeca = new double[MAX_SERVICOS][MAX_PECAS];
    static String[][] statusPeca = new String[MAX_SERVICOS][MAX_PECAS];
    static int[] quantidadePecas = new int[MAX_SERVICOS];
    static int quantidadeServicos = 0;

    static String[] placasVeiculo = new String[100];
    static String[] marcas = new String[100];
    static String[] modelos = new String[100];
    static int[] anos = new int[100];
    static int[] quilometragens = new int[100];
    static String[] donos = new String[100];
    static int totalVeiculos = 0;

    static String[] nomesFuncionarios = new String[100];
    static String[] telefonesFuncionarios = new String[100];
    static String[] cpfsFuncionarios = new String[100];
    static String[] cargosFuncionarios = new String[100];
    static String[] situacoesFuncionarios = new String[100];
    static int totalFuncionarios = 0;
    static String funcionarioLogado = "";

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

    static String[][] observacoes = new String[100][10];
    static int[] totalObservacoes = new int[100];

    public static void main(String[] args) {
        Scanner usuario = new Scanner(System.in);
        int tipoUsuario = -1;

        while (tipoUsuario != 0) {
            System.out.println("\n=== DALL CAR ===");
            System.out.println("1 - Administrador");
            System.out.println("2 - Funcionário");
            System.out.println("0 - Encerrar programa");
            System.out.print("Escolha: ");
            tipoUsuario = lerInt(usuario);

            if (tipoUsuario == 0) {
                break;
            }
            if (tipoUsuario != 1 && tipoUsuario != 2) {
                System.out.println("Opção inválida!");
                continue;
            }

            System.out.print("Nome (0 para voltar): ");
            String nome = usuario.nextLine().trim();
            if (nome.equals("0")) {
                continue;
            }
            System.out.print("CPF: ");
            String cpf = usuario.nextLine().trim();
            funcionarioLogado = "";

            if (tipoUsuario == 1 && nome.equalsIgnoreCase("Guto") && cpf.equals("12345")) {
                System.out.println("\nBem-vindo, administrador " + nome + "!");
                menuAdministrador(usuario);
            } else if (tipoUsuario == 2 && validarFuncionario(nome, cpf)) {
                funcionarioLogado = nome;
                System.out.println("\nBem-vindo, funcionário " + nome + "!");
                menuFuncionario(usuario);
                funcionarioLogado = "";
            } else {
                System.out.println("Credenciais incorretas ou funcionário inativo!");
            }
        }
        usuario.close();
        System.out.println("Programa encerrado. Até logo!");
    }

    public static int lerInt(Scanner sc) {
        while (true) {
            String entrada = sc.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.print("Digite um número inteiro válido: ");
            }
        }
    }

    public static double lerDouble(Scanner sc) {
        while (true) {
            String entrada = sc.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.print("Digite um valor válido: ");
            }
        }
    }

    public static boolean validarFuncionario(String nome, String cpf) {
        for (int i = 0; i < totalFuncionarios; i++) {
            if (nomesFuncionarios[i].equalsIgnoreCase(nome)) {
                return cpfsFuncionarios[i].equals(cpf) && situacoesFuncionarios[i].equals("Ativo");
            }
        }
        return nome.equalsIgnoreCase("Adilson") && cpf.equals("12345");
    }

    public static boolean funcionarioAtivo(String nome) {
        for (int i = 0; i < totalFuncionarios; i++) {
            if (nomesFuncionarios[i].equalsIgnoreCase(nome)) {
                return situacoesFuncionarios[i].equals("Ativo");
            }
        }
        return nome.equalsIgnoreCase("Adilson");
    }

    public static void menuAdministrador(Scanner usuario) {
        boolean sair = false;
        while (!sair) {
            System.out.println("\n--Menu do Adm--\n");
            System.out.println("1. Visão geral da Oficina");
            System.out.println("2. Gerenciar Atendimentos");
            System.out.println("3. Gerenciar Clientes");
            System.out.println("4. Gerenciar Veículos");
            System.out.println("5. Gerenciar Funcionários");
            System.out.println("6. Gerenciar Serviços e Orçamentos");
            System.out.println("7. Gerenciar Peças");
            System.out.println("8. Histórico e Relatórios");
            System.out.println("0. Sair");
            System.out.print("Escolha uma Opção: ");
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
                System.out.println("Opção Inválida!");
            }
        }
    }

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
            String situacao = status[i];
            boolean entregue = situacao.equals("Entregue");
            boolean cancelado = situacao.equals("Cancelado");
            boolean concluido = entregue || situacao.equals("Concluído") || situacao.equals("Finalizado");
            boolean pronto = situacao.equals("Pronto para Entregar") || situacao.equals("Pronto para Retirada");

            if (concluido) {
                concluidos++;
            } else if (pronto) {
                prontos++;
            } else if (!cancelado) {
                emAndamento++;
            }
            if (situacao.equals("Atrasado")) {
                atrasadosSinalizados++;
            }
            if (situacao.equals("Aguardando Aprovação")) {
                aprovacoesSinalizadas++;
            }

            if (!entregue && !cancelado && placasAtendimento[i] != null) {
                boolean placaJaContada = false;
                for (int j = 0; j < i; j++) {
                    String situacaoAnterior = status[j];
                    if (!situacaoAnterior.equals("Entregue") && !situacaoAnterior.equals("Cancelado")
                            && placasAtendimento[i].equalsIgnoreCase(placasAtendimento[j])) {
                        placaJaContada = true;
                        break;
                    }
                }
                if (!placaJaContada) {
                    veiculosNaOficina++;
                }
            }
        }

        for (int i = 0; i < quantidadeServicos; i++) {
            if (atendimentoEncerrado(numeroAtendimento[i])) {
                continue;
            }
            boolean faltaPeca = false;
            for (int p = 0; p < quantidadePecas[i]; p++) {
                if ("Aguardando".equalsIgnoreCase(statusPeca[i][p])) {
                    faltaPeca = true;
                }
            }
            if (faltaPeca) {
                servicosSemPecas++;
            }
        }

        for (int i = 0; i < totalPecas; i++) {
            if ("Pendente".equals(pecaSituacao[i])) {
                pecasIndisponiveis++;
            }
        }
        System.out.println("\n======================================");
        System.out.println(" DALLCAR - VISÃO GERAL");
        System.out.println("======================================");

        System.out.println("\n--- RESUMO DA OFICINA ---");
        System.out.println("Veiculos na Oficina: " + veiculosNaOficina);
        System.out.println("Atendimentos em Andamento: " + emAndamento);
        System.out.println("Atendimentos Concluídos: " + concluidos);
        System.out.println("Atendimentos Sinalizados como Atrasados: " + atrasadosSinalizados);
        System.out.println("Prontos para Retirada: " + prontos);

        System.out.println("\n--- ALERTAS IMPORTANTES ---");
        boolean temAlerta = false;
        if (atrasadosSinalizados > 0) {
            System.out.println("[!] " + atrasadosSinalizados + " Atendimento(s) sinalizado(s) como Atrasado(s).");
            temAlerta = true;
        }
        if (aprovacoesSinalizadas > 0) {
            System.out.println("[!] " + aprovacoesSinalizadas + " Atendimento(s) aguardando Aprovação.");
            temAlerta = true;
        }
        if (servicosSemPecas > 0) {
            System.out.println("[!] " + servicosSemPecas + " Serviço(s) com falta de Peças.");
            temAlerta = true;
        }
        if (!temAlerta) {
            System.out.println("Nenhum alerta identificado nos registros atuais.");
        }

        System.out.println("\n--- ATENDIMENTOS PRIORITARIOS ---");
        int prioritarios = 0;
        for (int i = 0; i < totalAtendimentos && prioritarios < 3; i++) {
            String situacao = status[i];
            if (atendimentoEncerrado(i + 1)) {
                continue;
            }
            boolean faltaPeca = temPendente(i + 1);
            for (int j = 0; j < quantidadeServicos; j++) {
                if (numeroAtendimento[j] == i + 1) {
                    for (int p = 0; p < quantidadePecas[j]; p++) {
                        if ("Aguardando".equalsIgnoreCase(statusPeca[j][p])) {
                            faltaPeca = true;
                        }
                    }
                }
            }
            if (situacao.equals("Atrasado") || situacao.equals("Prioridade")
                    || situacao.equals("Aguardando Aprovação") || faltaPeca) {
                String motivo = "PRIORIDADE";
                if (situacao.equals("Atrasado")) {
                    motivo = "ATRASADO";
                } else if (faltaPeca) {
                    motivo = "AGUARDANDO PEÇA";
                } else if (situacao.equals("Aguardando Aprovação")) {
                    motivo = "AGUARDANDO APROVAÇÃO";
                }
                System.out.println(placasAtendimento[i] + " - " + problemas[i] + " - " + motivo);
                prioritarios++;
            }
        }
        if (prioritarios == 0) {
            System.out.println("Nenhum Atendimento prioritario Identificado.");
        }

        System.out.println("\n--- PRÓXIMAS ENTREGAS ---");
        System.out.println("Sem previsões cadastradas (o sistema ainda não possui data prevista de entrega).");

        System.out.println("\n--- CONTROLE DE PEÇAS ---");
        System.out.println("Peças aguardando disponibilidade: " + pecasIndisponiveis);
        System.out.println("Peças recebidas hoje: Não Disponível (sem registro de recebimento).");
        System.out.println("Peças com entrega atrasada: Não Disponível (sem prazo da peça).");

        System.out.println("\n--- ORCAMENTOS ---");
        System.out.println("Atendimentos sinalizados como aguardando aprovação: " + aprovacoesSinalizadas);
        System.out.println("Aprovados / recusados: Não Disponível (sem controle de aprovação).");

        System.out.println("\n--- FUNCIONÁRIOS ---");
        boolean algumFuncionario = false;
        for (int i = 0; i < totalFuncionarios; i++) {
            int ativos = contarServicosAtivos(nomesFuncionarios[i]);
            System.out.println(nomesFuncionarios[i] + " - " + ativos + " Serviço(s) Ativo(s)");
            algumFuncionario = true;
        }

        for (int i = 0; i < quantidadeServicos; i++) {
            String responsavel = funcionariosServicos[i];
            if (responsavel == null || responsavel.isBlank()) {
                continue;
            }
            boolean listado = false;
            for (int f = 0; f < totalFuncionarios; f++) {
                if (responsavel.equalsIgnoreCase(nomesFuncionarios[f])) {
                    listado = true;
                }
            }
            for (int j = 0; j < i; j++) {
                if (responsavel.equalsIgnoreCase(funcionariosServicos[j])) {
                    listado = true;
                }
            }
            if (!listado) {
                System.out.println(responsavel + " - " + contarServicosAtivos(responsavel) + " Serviço(s) Ativo(s)");
                algumFuncionario = true;
            }
        }
        if (!algumFuncionario) {
            System.out.println("Nenhum funcionário ou responsável registrado.");
        }

        System.out.println("\n--- AGENDA DO DIA ---");
        System.out.println("Agenda ainda não cadastrada neste sistema.");

        System.out.println("\n--- MOVIMENTAÇÕES RECENTES ---");
        if (totalAtendimentos == 0 && quantidadeServicos == 0) {
            System.out.println("Nenhum atendimento ou serviço registrado.");
        } else {
            if (totalAtendimentos > 0) {
                int a = totalAtendimentos - 1;
                System.out.println("Último atendimento: " + placasAtendimento[a] + " - " + problemas[a]);
            }
            if (quantidadeServicos > 0) {
                int s = quantidadeServicos - 1;
                System.out.println("Último serviço: " + descricaoServicos[s]
                        + " (atendimento " + numeroAtendimento[s] + ")");
            }
        }

        System.out.println("\n--- DESEMPENHO DO MÊS ---");
        System.out.println("Atendimentos concluídos no mês: Não Disponível (sem data de conclusão).");
        System.out.println("Média de tempo por atendimento: Não Disponível (sem data de conclusão).");
        System.out.println("======================================");
    }

    public static int contarServicosAtivos(String nomeFuncionario) {
        int total = 0;
        for (int i = 0; i < quantidadeServicos; i++) {
            if (funcionariosServicos[i] != null
                    && funcionariosServicos[i].equalsIgnoreCase(nomeFuncionario)) {
                int posicaoAtendimento = numeroAtendimento[i] - 1;
                if (posicaoAtendimento >= 0 && posicaoAtendimento < totalAtendimentos) {
                    String situacao = status[posicaoAtendimento];
                    if (!situacao.equals("Entregue") && !situacao.equals("Concluído")
                            && !situacao.equals("Finalizado") && !situacao.equals("Cancelado")) {
                        total++;
                    }
                }
            }
        }
        return total;
    }

    public static void menuClientes(Scanner sc) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== CLIENTES - OFICINA ===");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Listar Clientes");
            System.out.println("3 - Buscar Cliente");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = lerInt(sc);

            if (opcao == 1) {
                if (totalClientes < 100) {
                    System.out.print("Nome: ");
                    String nome = sc.nextLine().trim();
                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();
                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();
                    if (nome.isBlank() || telefone.isBlank() || endereco.isBlank()) {
                        System.out.println("Preencha todos os campos!");
                    } else {
                        nomes[totalClientes] = nome;
                        telefones[totalClientes] = telefone;
                        enderecos[totalClientes] = endereco;
                        totalClientes++;
                        System.out.println("Cliente Cadastrado!");
                    }
                } else {
                    System.out.println("Limite de Clientes Atingido!");
                }
            } else if (opcao == 2) {
                if (totalClientes == 0) {
                    System.out.println("Nenhum Cliente Cadastrado!");
                } else {
                    for (int i = 0; i < totalClientes; i++) {
                        System.out.println("\nCliente " + (i + 1));
                        System.out.println("Nome: " + nomes[i]);
                        System.out.println("Telefone: " + telefones[i]);
                        System.out.println("Endereço: " + enderecos[i]);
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
                        System.out.println("Endereço: " + enderecos[i]);
                        encontrado = true;
                    }
                }
                if (!encontrado) {
                    System.out.println("Cliente não Encontrado!");
                }
            } else if (opcao == 0) {
                System.out.println("Voltando ao Menu...");
            } else {
                System.out.println("Opcao Inválida!");
            }
        }
    }

    public static void menuVeiculos(Scanner enter) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== VEICULOS - OFICINA ===");
            System.out.println("1 - Consultar Veículos");
            System.out.println("2 - Cadastrar Veículo");
            System.out.println("0 - Voltar");
            System.out.print("Comando: ");
            opcao = lerInt(enter);

            if (opcao == 1) {
                if (totalVeiculos == 0) {
                    System.out.println("Nenhum Veículo cadastrado!");
                } else {
                    for (int i = 0; i < totalVeiculos; i++) {
                        System.out.println("\nVeículo " + (i + 1));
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
                    System.out.println("Limite de Veículos atingido!");
                    continue;
                }
                int i = totalVeiculos;
                System.out.print("Cadastre a placa do Veículo: ");
                String placa = enter.nextLine().trim();
                System.out.print("Cadastre o modelo do Veículo: ");
                String modelo = enter.nextLine();
                System.out.print("Cadastre a marca do Veículo: ");
                String marca = enter.nextLine();
                System.out.print("Cadastre a quilometragem do Veículo: ");
                int km = lerInt(enter);
                System.out.print("Cadastre o ano do Veículo: ");
                int ano = lerInt(enter);
                while (ano < 1886 || ano > 9999) {
                    System.out.print("Ano inválido! Insira novamente: ");
                    ano = lerInt(enter);
                }
                System.out.print("Cadastre o dono do Veículo: ");
                String dono = enter.nextLine().trim();

                if (placa.isBlank() || modelo.isBlank() || marca.isBlank() || dono.isBlank() || km < 0) {
                    System.out.println("Dados inválidos! Cadastro cancelado.");
                    continue;
                }

                boolean placaExiste = false;
                for (int v = 0; v < totalVeiculos; v++) {
                    if (placasVeiculo[v].equalsIgnoreCase(placa)) {
                        placaExiste = true;
                    }
                }
                if (placaExiste) {
                    System.out.println("Placa já cadastrada!");
                    continue;
                }
                boolean clienteExiste = false;
                for (int c = 0; c < totalClientes; c++) {
                    if (nomes[c].equalsIgnoreCase(dono)) {
                        dono = nomes[c];
                        clienteExiste = true;
                        break;
                    }
                }
                if (!clienteExiste) {
                    System.out.println("Cliente não cadastrado! Cadastre-o no menu Clientes primeiro.");
                    continue;
                }
                placasVeiculo[i] = placa;
                modelos[i] = modelo;
                marcas[i] = marca;
                quilometragens[i] = km;
                anos[i] = ano;
                donos[i] = dono;
                totalVeiculos++;
                System.out.println("Veículo Cadastrado!");
            } else if (opcao == 0) {
                System.out.println("Voltando ao menu...");
            } else {
                System.out.println("Opção Inválida!");
            }
        }
    }

    public static void menuFuncionarios(Scanner sc) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== GERENCIAR FUNCIONARIOS ===");
            System.out.println("1 - Cadastrar Funcionário");
            System.out.println("2 - Listar Funcionários");
            System.out.println("3 - Buscar Funcionário");
            System.out.println("4 - Alterar situação do Funcionário");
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
                    System.out.print("CPF para login: ");
                    String cpf = sc.nextLine().trim();
                    boolean existe = nome.equalsIgnoreCase("Guto") ||
                            (cpf.equals("12345") && !nome.equalsIgnoreCase("Adilson"));
                    for (int i = 0; i < totalFuncionarios; i++) {
                        if (nomesFuncionarios[i].equalsIgnoreCase(nome) || cpfsFuncionarios[i].equals(cpf)) {
                            existe = true;
                        }
                    }
                    if (existe) {
                        System.out.println("Nome ou CPF já utilizado ou reservado!");
                    } else if (nome.isBlank() || telefone.isBlank() || cargo.isBlank() || cpf.isBlank()) {
                        System.out.println("Preencha todos os campos!");
                    } else {
                        nomesFuncionarios[totalFuncionarios] = nome;
                        telefonesFuncionarios[totalFuncionarios] = telefone;
                        cargosFuncionarios[totalFuncionarios] = cargo;
                        cpfsFuncionarios[totalFuncionarios] = cpf;
                        situacoesFuncionarios[totalFuncionarios] = "Ativo";
                        totalFuncionarios++;
                        System.out.println("Funcionário Cadastrado!");
                    }
                } else {
                    System.out.println("Limite de Funcionários atingido!");
                }
            } else if (opcao == 2) {
                if (totalFuncionarios == 0) {
                    System.out.println("Nenhum Funcionário cadastrado!");
                } else {
                    for (int i = 0; i < totalFuncionarios; i++) {
                        System.out.println("\nFuncionário " + (i + 1));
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
                        System.out.println("\nFuncionário " + (i + 1));
                        System.out.println("Nome: " + nomesFuncionarios[i]);
                        System.out.println("Telefone: " + telefonesFuncionarios[i]);
                        System.out.println("Cargo: " + cargosFuncionarios[i]);
                        System.out.println("Situacao: " + situacoesFuncionarios[i]);
                        encontrado = true;
                    }
                }
                if (!encontrado) {
                    System.out.println("Funcionário não encontrado!");
                }
            } else if (opcao == 4) {
                System.out.print("Numero do Funcionário na lista: ");
                int numero = lerInt(sc);
                if (numero < 1 || numero > totalFuncionarios) {
                    System.out.println("Funcionário não encontrado!");
                } else {
                    int i = numero - 1;
                    System.out.println("Funcionário: " + nomesFuncionarios[i]);
                    System.out.println("1 - Ativo");
                    System.out.println("2 - Inativo");
                    System.out.print("Escolha: ");
                    int situacao = lerInt(sc);
                    if (situacao == 1) {
                        situacoesFuncionarios[i] = "Ativo";
                        System.out.println("Situação Atualizada!");
                    } else if (situacao == 2) {
                        situacoesFuncionarios[i] = "Inativo";
                        System.out.println("Situação Atualizada!");
                    } else {
                        System.out.println("Opção Inválida!");
                    }
                }
            } else if (opcao == 0) {
                System.out.println("Voltando ao menu do Administrador...");
            } else {
                System.out.println("Opção Inválida!");
            }
        }
    }

    public static void menuAtendimentos(Scanner sc) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== GERENCIAR ATENDIMENTOS ===");
            System.out.println("1 - Registrar Atendimento");
            System.out.println("2 - Consultar Atendimentos");
            System.out.println("3 - Consultar Detalhes");
            System.out.println("4 - Alterar Status");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = lerInt(sc);
            if (opcao == 1) {
                registrarAtendimento(sc);
            } else if (opcao == 2) {
                consultarAtendimentos();
            } else if (opcao == 3) {
                consultarDetalhes(sc);
            } else if (opcao == 4) {
                atualizarStatusAdministrador(sc);
            } else if (opcao == 0) {
                System.out.println("Voltando ao Menu...");
            } else {
                System.out.println("Opcao Inválida!");
            }
        }
    }

    public static void registrarAtendimento(Scanner sc) {
        if (totalAtendimentos < 100) {
            System.out.print("Placa do Veículo: ");
            String placa = sc.nextLine().trim();
            System.out.print("Data de Entrada (dd/mm/aaaa): ");
            String data = sc.nextLine();
            System.out.print("Problema Relatado: ");
            String problema = sc.nextLine();
            if (placa.isBlank() || data.isBlank() || problema.isBlank()) {
                System.out.println("Preencha Todos os Campos!");
            } else {
                boolean veiculoExiste = false;
                for (int i = 0; i < totalVeiculos; i++) {
                    if (placasVeiculo[i].equalsIgnoreCase(placa)) {
                        veiculoExiste = true;
                    }
                }
                if (!veiculoExiste) {
                    System.out.println("Veículo não cadastrado! Cadastre-o primeiro.");
                    return;
                }
                placasAtendimento[totalAtendimentos] = placa;
                datas[totalAtendimentos] = data;
                problemas[totalAtendimentos] = problema;
                status[totalAtendimentos] = statusInicial;
                totalAtendimentos++;
                System.out.println("Atendimento Número " + totalAtendimentos + " Registrado!");
            }
        } else {
            System.out.println("Limite de Atendimentos Atingido!");
        }
    }

    public static void consultarAtendimentos() {
        if (totalAtendimentos == 0) {
            System.out.println("Nenhum Atendimento Registrado!");
        } else {
            for (int i = 0; i < totalAtendimentos; i++) {
                System.out.println("\nAtendimento " + (i + 1));
                System.out.println("Placa: " + placasAtendimento[i]);
                System.out.println("Data de Entrada: " + datas[i]);
                System.out.println("Problema Relatado: " + problemas[i]);
                System.out.println("Status: " + status[i]);
                listarPecasDoAtendimento(i + 1, true);
            }
        }
    }

    public static void atualizarStatusAdministrador(Scanner sc) {
        int numero = pedirAtendimento(sc);
        if (numero == 0) {
            return;
        }
        int i = numero - 1;
        if (temPendente(numero)) {
            System.out.println("Resolva as peças pendentes antes de alterar o status.");
            return;
        }
        System.out.println("Status atual: " + status[i]);
        System.out.println("1 - Aguardando");
        System.out.println("2 - Em Manutenção");
        System.out.println("3 - Em teste");
        System.out.println("4 - Pronto para Entregar");
        System.out.println("5 - Entregue");
        System.out.println("6 - Aguardando Aprovação");
        System.out.println("7 - Atrasado");
        System.out.println("8 - Prioridade");
        System.out.println("9 - Cancelado");
        System.out.println("0 - Voltar");
        System.out.print("Escolha: ");
        int opcao = lerInt(sc);
        if (opcao == 1) {
            status[i] = "Aguardando";
        } else if (opcao == 2) {
            status[i] = "Em Manutenção";
        } else if (opcao == 3) {
            status[i] = "Em teste";
        } else if (opcao == 4) {
            status[i] = "Pronto para Entregar";
        } else if (opcao == 5) {
            status[i] = "Entregue";
        } else if (opcao == 6) {
            status[i] = "Aguardando Aprovação";
        } else if (opcao == 7) {
            status[i] = "Atrasado";
        } else if (opcao == 8) {
            status[i] = "Prioridade";
        } else if (opcao == 9) {
            status[i] = "Cancelado";
        } else if (opcao == 0) {
            return;
        } else {
            System.out.println("Opção inválida!");
            return;
        }
        System.out.println("Status atualizado para: " + status[i]);
    }

    public static void menuServicos(Scanner tec) {
        int opcao;
        do {
            System.out.println("\n=== SERVICOS DALL CAR ===");
            System.out.println("1 - Cadastrar Serviços");
            System.out.println("2 - Consultar Atendimento");
            System.out.println("0 - Voltar");
            System.out.print("Opcao: ");
            opcao = lerInt(tec);

            switch (opcao) {
                case 1:
                    if (quantidadeServicos < MAX_SERVICOS) {
                        int posicao = quantidadeServicos;
                        System.out.print("N* do Atendimento: ");
                        int numero = lerInt(tec);
                        if (numero < 1 || numero > totalAtendimentos) {
                            System.out.println("Atendimento Não existe. Registre o Atendimento primeiro.");
                            break;
                        }
                        if (atendimentoEncerrado(numero)) {
                            System.out.println("Atendimento encerrado.");
                            break;
                        }
                        numeroAtendimento[posicao] = numero;
                        System.out.print("Descrição do Serviço: ");
                        String descricao = tec.nextLine();
                        if (descricao.isBlank()) {
                            System.out.println("Descrição Obrigatória. Cadastro Cancelado.");
                            break;
                        }
                        descricaoServicos[posicao] = descricao;
                        System.out.print("Valor da mão de obra: R$ ");
                        double valorMaoObra = lerDouble(tec);
                        if (valorMaoObra < 0 || !Double.isFinite(valorMaoObra)) {
                            System.out.println("Valor Inválido. Cadastro Cancelado.");
                            break;
                        }
                        maoObra[posicao] = valorMaoObra;
                        System.out.print("Quantidade de Peças (0 a 10): ");
                        int qtd = lerInt(tec);
                        if (qtd < 0 || qtd > MAX_PECAS) {
                            System.out.println("Quantidade Inválida. Cadastro Cancelado.");
                            break;
                        }
                        if (totalPecas + qtd > LIMITE) {
                            System.out.println("Limite de Peças Atingido!");
                            break;
                        }
                        quantidadePecas[posicao] = qtd;
                        double somaPecas = 0;
                        boolean cadastroValido = true;
                        for (int p = 0; p < qtd; p++) {
                            System.out.println("\nPeça " + (p + 1));
                            System.out.print("Descrição: ");
                            descricaoPeca[posicao][p] = tec.nextLine();
                            System.out.print("Valor: R$ ");
                            valorPeca[posicao][p] = lerDouble(tec);
                            if (descricaoPeca[posicao][p].isBlank() ||
                                valorPeca[posicao][p] < 0 || !Double.isFinite(valorPeca[posicao][p])) {
                                System.out.println("Dados da Peça Inválidos. Cadastro Cancelado.");
                                cadastroValido = false;
                                break;
                            }
                            System.out.print("A Peça está Disponível? (S/N): ");
                            String resposta = tec.nextLine().trim();
                            while (!resposta.equalsIgnoreCase("S") && !resposta.equalsIgnoreCase("N")) {
                                System.out.print("Digite S ou N: ");
                                resposta = tec.nextLine().trim();
                            }
                            if (resposta.equalsIgnoreCase("S")) {
                                statusPeca[posicao][p] = "Disponível";
                            } else {
                                statusPeca[posicao][p] = "Aguardando";
                            }
                            somaPecas += valorPeca[posicao][p];
                        }
                        if (!cadastroValido) {
                            break;
                        }

                        System.out.print("Funcionário responsável pelo serviço: ");
                        String responsavel = tec.nextLine().trim();
                        if (!funcionarioAtivo(responsavel)) {
                            System.out.println("Funcionário não cadastrado ou inativo. Cadastro cancelado.");
                            break;
                        }
                        funcionariosServicos[posicao] = responsavel;
                        totalServico[posicao] = maoObra[posicao] + somaPecas;
                        quantidadeServicos++;
                        for (int p = 0; p < qtd; p++) {
                            registrarPecaDoServico(descricaoPeca[posicao][p], valorPeca[posicao][p],
                                    "Disponível".equals(statusPeca[posicao][p]), numero, posicao, p);
                        }
                        System.out.println("\nServiço cadastrado!");
                        System.out.printf("Total do serviço: R$ %.2f%n", totalServico[posicao]);
                    } else {
                        System.out.println("Limite de serviços atingido!");
                    }
                    break;

                case 2:
                    System.out.print("Número do atendimento para consultar: ");
                    int atendimentoBusca = lerInt(tec);
                    boolean encontrou = false;
                    double totalAtendimento = 0;
                    for (int i = 0; i < quantidadeServicos; i++) {
                        if (numeroAtendimento[i] == atendimentoBusca) {
                            encontrou = true;
                            System.out.println("\nServiço: " + descricaoServicos[i]);
                            System.out.println("Funcionário responsável: " + funcionariosServicos[i]);
                            System.out.printf("Mão de obra: R$ %.2f%n", maoObra[i]);
                            for (int p = 0; p < quantidadePecas[i]; p++) {
                                System.out.println("Peça: " + descricaoPeca[i][p]);
                                System.out.printf("Valor: R$ %.2f%n", valorPeca[i][p]);
                                System.out.println("Situação: " + statusPeca[i][p]);
                            }
                            System.out.printf("Total do serviço: R$ %.2f%n", totalServico[i]);
                            totalAtendimento += totalServico[i];
                        }
                    }
                    if (encontrou) {
                        System.out.printf("\nTotal do atendimento: R$ %.2f%n", totalAtendimento);
                    } else {
                        System.out.println("Nenhum serviço encontrado para esse atendimento.");
                    }
                    break;

                case 0:
                    System.out.println("Voltando ao menu...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    public static void menuPecas(Scanner sc) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== GERENCIAR PEÇAS ===");
            avisarSemPrevisao();
            System.out.println("1 - Cadastrar Peça");
            System.out.println("2 - Listar Peças");
            System.out.println("3 - Listar Pendentes");
            System.out.println("4 - Buscar Peça");
            System.out.println("5 - Alterar Peça");
            System.out.println("6 - Marcar como Recebida");
            System.out.println("7 - Excluir Peça");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = lerInt(sc);
            switch (opcao) {
                case 1:
                    cadastrarPeca(sc);
                    break;
                case 2:
                    listarPecas(true);
                    break;
                case 3:
                    listarPendentes(true);
                    break;
                case 4:
                    buscarPeca(sc);
                    break;
                case 5:
                    alterarPeca(sc);
                    break;
                case 6:
                    marcarRecebida(sc);
                    break;
                case 7:
                    excluirPeca(sc);
                    break;
                case 0:
                    System.out.println("Voltando ao menu...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    static void cadastrarPeca(Scanner sc) {
        if (totalPecas >= LIMITE) {
            System.out.println("Limite de Peças atingido!");
            return;
        }

        if (totalAtendimentos == 0) {
            System.out.println("Nenhum atendimento registrado. Registre o atendimento primeiro.");
            return;
        }

        System.out.print("Número do atendimento que precisa da peça: ");
        int atendimento = lerInt(sc);

        if (atendimento < 1 || atendimento > totalAtendimentos) {
            System.out.println("Atendimento não existe. Registre o atendimento primeiro.");
            return;
        }

        if (atendimentoEncerrado(atendimento)) {
            System.out.println("Esse atendimento está encerrado.");
            return;
        }

        System.out.print("Nome da Peça: ");
        String nome = sc.nextLine().trim();
        System.out.print("Quantidade: ");
        int quantidade = lerInt(sc);
        System.out.print("Valor unitario R$ (0 se ainda não souber): ");
        double valor = lerDouble(sc);
        System.out.print("Fornecedor (Enter se não souber): ");
        String fornecedor = sc.nextLine();
        System.out.print("Previsao de chegada dd/mm/aaaa (Enter se não souber): ");
        String previsao = sc.nextLine();

        if (nome.isBlank() || quantidade < 1 || valor < 0 || !Double.isFinite(valor)) {
            System.out.println("Dados inválidos! Cadastro cancelado.");
            return;
        }

        if (fornecedor.isBlank()) {
            fornecedor = "A definir";
        }
        if (previsao.isBlank()) {
            previsao = "A definir";
        }

        adicionarPeca(nome, quantidade, valor, fornecedor, previsao, atendimento);

        System.out.println("Peça cadastrada! O atendimento " + atendimento + " ficou como: Aguardando Peça");
    }

    static void listarPecas(boolean admin) {
        if (totalPecas == 0) {
            System.out.println("Nenhuma Peça Cadastrada!");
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
            System.out.println("Nenhuma Peça Pendente!");
        }
    }

    static void buscarPeca(Scanner sc) {
        System.out.print("Digite o nome da Peça ou a Placa do Veículo: ");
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
            System.out.println("Peça não encontrada!");
        }
    }

    static void alterarPeca(Scanner sc) {
        if (totalPecas == 0) {
            System.out.println("Nenhuma Peça cadastrada!");
            return;
        }

        System.out.print("Número da Peça na lista: ");
        int numero = lerInt(sc);

        if (numero < 1 || numero > totalPecas) {
            System.out.println("Peça Não encontrada!");
            return;
        }

        int i = numero - 1;
        mostrarPeca(i, true);

        System.out.println("\nO que deseja alterar?");
        System.out.println("1 - Quantidade");
        System.out.println("2 - Valor unitário");
        System.out.println("3 - Fornecedor");
        System.out.println("4 - Previsão de chegada");
        System.out.println("0 - Cancelar");
        System.out.print("Escolha: ");
        int campo = lerInt(sc);

        if (campo == 1) {
            System.out.print("Nova quantidade: ");
            int quantidade = lerInt(sc);
            if (quantidade < 1) {
                System.out.println("Quantidade Inválida!");
            } else {
                pecaQuantidade[i] = quantidade;
                atualizarValorPecaServico(i);
                System.out.println("Peça alterada!");
            }
        } else if (campo == 2) {
            System.out.print("Novo valor unitário R$: ");
            double valor = lerDouble(sc);
            if (valor < 0 || !Double.isFinite(valor)) {
                System.out.println("Valor inválido!");
            } else {
                pecaValor[i] = valor;
                atualizarValorPecaServico(i);
                System.out.println("Peça alterada!");
            }
        } else if (campo == 3) {
            System.out.print("Novo Fornecedor: ");
            String fornecedor = sc.nextLine();
            if (fornecedor.isBlank()) {
                System.out.println("Fornecedor inválido!");
            } else {
                pecaFornecedor[i] = fornecedor;
                System.out.println("Peça alterada!");
            }
        } else if (campo == 4) {
            System.out.print("Nova previsão de chegada (dd/mm/aaaa): ");
            String previsao = sc.nextLine();
            if (previsao.isBlank()) {
                System.out.println("Previsão inválida!");
            } else {
                pecaPrevisao[i] = previsao;
                System.out.println("Peça alterada!");
            }
        } else if (campo == 0) {
            System.out.println("Alteração Cancelada.");
        } else {
            System.out.println("Opção Inválida!");
        }
    }

    static void marcarRecebida(Scanner sc) {
        if (totalPecas == 0) {
            System.out.println("Nenhuma Peça Cadastrada!");
            return;
        }

        System.out.print("Número da Peça na lista: ");
        int numero = lerInt(sc);

        if (numero < 1 || numero > totalPecas) {
            System.out.println("Peça não encontrada!");
            return;
        }

        int i = numero - 1;

        if (pecaSituacao[i].equals("Recebida")) {
            System.out.println("Essa Peça ja foi marcada como recebida!");
            return;
        }

        pecaSituacao[i] = "Recebida";

        if (pecaServico[i] >= 0) {
            statusPeca[pecaServico[i]][pecaPosicao[i]] = "Disponível";
        }

        System.out.println("Peça marcada como recebida!");

        liberarAtendimento(pecaAtendimento[i]);
    }

    static void excluirPeca(Scanner sc) {
        if (totalPecas == 0) {
            System.out.println("Nenhuma Peça Cadastrada!");
            return;
        }

        System.out.print("Número da Peça na lista: ");
        int numero = lerInt(sc);

        if (numero < 1 || numero > totalPecas) {
            System.out.println("Peça não encontrada!");
            return;
        }

        int i = numero - 1;

        if (pecaSituacao[i].equals("Recebida")) {
            System.out.println("Peça recebida faz parte do histórico e não pode ser excluída.");
            return;
        }

        if (pecaServico[i] >= 0) {
            System.out.println("Essa Peça faz parte de um serviço cadastrado e não pode ser excluída.");
            System.out.println("Quando ela chegar, marque como recebida.");
            return;
        }

        mostrarPeca(i, true);
        System.out.print("\nTem certeza que deseja excluir? (S/N): ");
        String resposta = sc.nextLine();

        if (!resposta.equalsIgnoreCase("S")) {
            System.out.println("Exclusão Cancelada.");
            return;
        }

        int atendimento = pecaAtendimento[i];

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
        System.out.println("Peça excluída!");

        liberarAtendimento(atendimento);
    }

    static void avisarSemPrevisao() {
        int quantidade = 0;

        for (int i = 0; i < totalPecas; i++) {
            if (pecaSituacao[i].equals("Pendente") && pecaPrevisao[i].equals(PREVISAO_PADRAO)) {
                quantidade++;
            }
        }

        if (quantidade > 0) {
            System.out.println("\n>>> ATENÇÃO: " + quantidade + " Peça(s) pendente(s) sem previsão de chegada. Use a opção 5 para informar.");
        }
    }

    public static void menuRelatorios(Scanner sc) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== HISTORICO E RELATORIOS ===");
            System.out.println("1 - Resumo Geral da Oficina");
            System.out.println("2 - Histórico dos Atendimentos");
            System.out.println("3 - Relatório de Serviços e Valores");
            System.out.println("4 - Consultar Histórico por Placa");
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
                System.out.println("Clientes Cadastrados: " + totalClientes);
                System.out.println("Veículos Cadastrados: " + totalVeiculos);
                System.out.println("Funcionários Cadastrados: " + totalFuncionarios);
                System.out.println("Funcionários Ativos: " + ativos);
                System.out.println("Atendimentos Registrados: " + totalAtendimentos);
                System.out.println("Serviços Cadastrados: " + quantidadeServicos);
                System.out.printf("Soma dos Serviços Orçados: R$ %.2f%n", valorTotal);
            } else if (opcao == 2) {
                if (totalAtendimentos == 0) {
                    System.out.println("Nenhum atendimento registrado!");
                } else {
                    for (int i = 0; i < totalAtendimentos; i++) {
                        System.out.println("\nAtendimento " + (i + 1));
                        System.out.println("Placa: " + placasAtendimento[i]);
                        System.out.println("Data de entrada: " + datas[i]);
                        System.out.println("Problema: " + problemas[i]);
                        System.out.println("Situação: " + status[i]);
                    }
                }
            } else if (opcao == 3) {
                if (quantidadeServicos == 0) {
                    System.out.println("Nenhum Serviço Cadastrado!");
                } else {
                    double valorTotal = 0;
                    for (int i = 0; i < quantidadeServicos; i++) {
                        System.out.println("\nServiço " + (i + 1));
                        System.out.println("Atendimento: " + numeroAtendimento[i]);
                        System.out.println("Descrição: " + descricaoServicos[i]);
                        System.out.printf("Mao de Obra: R$ %.2f%n", maoObra[i]);
                        System.out.println("Quantidade de Peças: " + quantidadePecas[i]);
                        System.out.printf("Total do Serviço: R$ %.2f%n", totalServico[i]);
                        valorTotal += totalServico[i];
                    }
                    System.out.printf("\nTOTAL ORÇADO: R$ %.2f%n", valorTotal);
                }
            } else if (opcao == 4) {
                System.out.print("Digite a Placa do Veículo: ");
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
                        System.out.println("Situação: " + status[i]);
                        for (int j = 0; j < quantidadeServicos; j++) {
                            if (numeroAtendimento[j] == numero) {
                                System.out.println("Serviço: " + descricaoServicos[j]);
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
                System.out.println("Opcão inválida!");
            }
        }
    }

    public static void menuFuncionario(Scanner usuario) {
        boolean sair = false;
        while (!sair) {
            System.out.println("\n--Menu do Funcionário--\n");
            System.out.println("1. Meu Perfil");
            System.out.println("2. Meus Serviços");
            System.out.println("3. Atendimentos");
            System.out.println("4. Meu Histórico");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = lerInt(usuario);

            if (opcao == 1) {
                verPerfilFuncionario();
            } else if (opcao == 2) {
                meusServicos();
            } else if (opcao == 3) {
                menuAtendimentosFuncionario(usuario);
            } else if (opcao == 4) {
                historicoFuncionario(funcionarioLogado);
            }  else if (opcao == 0) {
                sair = true;
                System.out.println("Saindo do painel do funcionário...");
            } else {
                System.out.println("Opção Inválida!");
            }
        }
    }

    public static void verPerfilFuncionario() {
        System.out.println("\n=== MEU PERFIL ===");
        boolean encontrado = false;
        for (int i = 0; i < totalFuncionarios; i++) {
            if (nomesFuncionarios[i].equalsIgnoreCase(funcionarioLogado)) {
                System.out.println("Nome: " + nomesFuncionarios[i]);
                System.out.println("Telefone: " + telefonesFuncionarios[i]);
                System.out.println("Cargo: " + cargosFuncionarios[i]);
                System.out.println("Situação: " + situacoesFuncionarios[i]);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("Nome: " + funcionarioLogado);
            System.out.println("Dados complementares ainda não cadastrados pelo administrador.");
        }
        System.out.println("================================");
    }

    public static void meusServicos() {
        System.out.println("\n=== MEUS SERVIÇOS ===");
        boolean encontrado = false;
        for (int i = 0; i < quantidadeServicos; i++) {
            int numero = numeroAtendimento[i];
            if (funcionariosServicos[i].equalsIgnoreCase(funcionarioLogado) && !atendimentoEncerrado(numero)) {
                encontrado = true;
                System.out.println("\nServiço: " + descricaoServicos[i]);
                mostrarResumo(numero - 1);
                for (int p = 0; p < quantidadePecas[i]; p++) {
                    System.out.println("Peça: " + descricaoPeca[i][p] + " - " + statusPeca[i][p]);
                }
            }
        }
        if (!encontrado) {
            System.out.println("Nenhum serviço ativo encontrado.");
        }
    }

    static void menuAtendimentosFuncionario(Scanner sc) {
        int opcao;
        do {
            System.out.println("\n=== ATENDIMENTOS - FUNCIONÁRIO ===");
            System.out.println("1 - Listar Atendimentos");
            System.out.println("2 - Consultar Detalhes");
            System.out.println("3 - Buscar por Placa");
            System.out.println("4 - Atualizar Status");
            System.out.println("5 - Registrar Observação");
            System.out.println("6 - Solicitar Peça");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = lerInt(sc);
            if (opcao == 1) {
                listarAtendimentos();
            } else if (opcao == 2) {
                consultarDetalhes(sc);
            } else if (opcao == 3) {
                buscarPorPlaca(sc);
            } else if (opcao == 4) {
                atualizarStatus(sc);
            } else if (opcao == 5) {
                registrarObservacao(sc);
            } else if (opcao == 6) {
                solicitarPeca(sc);
            } else if (opcao != 0) {
                System.out.println("Opção Inválida!");
            }
        } while (opcao != 0);
    }

    static void listarAtendimentos() {
        boolean encontrou = false;
        for (int i = 0; i < totalAtendimentos; i++) {
            if (atendimentoDoFuncionario(i + 1)) {
                mostrarResumo(i);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum atendimento atribuído a você!");
        }
    }

    static void consultarDetalhes(Scanner sc) {
        int numero = pedirAtendimento(sc);
        if (numero == 0) {
            return;
        }
        int i = numero - 1;
        mostrarResumo(i);
        boolean achouVeiculo = false;
        for (int v = 0; v < totalVeiculos; v++) {
            if (placasVeiculo[v].equalsIgnoreCase(placasAtendimento[i])) {
                System.out.println("\n-- Veículo --");
                System.out.println("Marca: " + marcas[v]);
                System.out.println("Modelo: " + modelos[v]);
                System.out.println("Ano: " + anos[v]);
                System.out.println("Quilometragem: " + quilometragens[v]);
                System.out.println("Cliente: " + donos[v]);
                achouVeiculo = true;
            }
        }
        if (!achouVeiculo) {
            System.out.println("\nVeículo não encontrado no cadastro de Veículos.");
        }
        System.out.println("\n-- Serviços --");
        boolean achouServico = false;
        for (int s = 0; s < quantidadeServicos; s++) {
            if (numeroAtendimento[s] == numero && (funcionarioLogado.isBlank() ||
                    funcionariosServicos[s].equalsIgnoreCase(funcionarioLogado))) {
                System.out.println("Serviço: " + descricaoServicos[s]);
                achouServico = true;
            }
        }
        if (!achouServico) {
            System.out.println("Nenhum Serviço cadastrado.");
        }
        System.out.println("\n-- Peças --");
        listarPecasDoAtendimento(numero, funcionarioLogado.isBlank());
        System.out.println("\n-- Observações --");
        if (totalObservacoes[i] == 0) {
            System.out.println("Nenhuma Observação registrada.");
        } else {
            for (int o = 0; o < totalObservacoes[i]; o++) {
                System.out.println((o + 1) + " - " + observacoes[i][o]);
            }
        }
    }

    static void buscarPorPlaca(Scanner sc) {
        System.out.print("Digite a Placa do Veículo: ");
        String placa = sc.nextLine().trim();
        boolean encontrou = false;
        for (int i = 0; i < totalAtendimentos; i++) {
            if (placasAtendimento[i].equalsIgnoreCase(placa) &&
                    (funcionarioLogado.isBlank() || atendimentoDoFuncionario(i + 1))) {
                mostrarResumo(i);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum Atendimento encontrado para essa Placa!");
        }
    }

    static void atualizarStatus(Scanner sc) {
        int numero = pedirAtendimento(sc);
        if (numero == 0) {
            return;
        }
        int i = numero - 1;
        if (atendimentoEncerrado(numero)) {
            System.out.println("Atendimento encerrado. Somente o administrador pode alterar.");
            return;
        }
        if (temPendente(numero)) {
            System.out.println("Esse Atendimento tem peça pendente. O status volta sozinho quando o Administrador marcar a Peça como recebida.");
            return;
        }
        System.out.println("Status Atual: " + status[i]);
        System.out.println("1 - Em Manutenção");
        System.out.println("2 - Em teste");
        System.out.println("3 - Pronto para Entregar");
        System.out.println("0 - Cancelar");
        System.out.print("Escolha: ");
        int opcao = lerInt(sc);
        if (opcao == 1) {
            status[i] = "Em Manutenção";
        } else if (opcao == 2) {
            status[i] = "Em teste";
        } else if (opcao == 3) {
            status[i] = "Pronto para Entregar";
        } else if (opcao == 0) {
            System.out.println("Alteração cancelada.");
            return;
        } else {
            System.out.println("Opção inválida!");
            return;
        }
        System.out.println("Status atualizado para: " + status[i]);
    }

    static void registrarObservacao(Scanner sc) {
        int numero = pedirAtendimento(sc);
        if (numero == 0) {
            return;
        }
        int i = numero - 1;
        if (atendimentoEncerrado(numero)) {
            System.out.println("Atendimento encerrado!");
            return;
        }
        if (totalObservacoes[i] >= 10) {
            System.out.println("Limite de observações desse atendimento atingido!");
            return;
        }
        System.out.print("Observacao: ");
        String texto = sc.nextLine();
        if (texto.isBlank()) {
            System.out.println("Observação vazia. Nada foi salvo.");
            return;
        }
        observacoes[i][totalObservacoes[i]] = texto;
        totalObservacoes[i]++;
        System.out.println("Observação registrada!");
    }

    static void solicitarPeca(Scanner sc) {
        int numero = pedirAtendimento(sc);
        if (numero == 0) {
            return;
        }
        solicitarPeca(sc, numero);
    }

    static void solicitarPeca(Scanner sc, int atendimento) {
        if (atendimento < 1 || atendimento > totalAtendimentos) {
            System.out.println("Atendimento inválido!");
            return;
        }

        if (totalPecas >= LIMITE) {
            System.out.println("Limite de Peças atingido!");
            return;
        }

        if (atendimentoEncerrado(atendimento)) {
            System.out.println("Esse atendimento está encerrado.");
            return;
        }

        System.out.print("Nome da Peça necessária: ");
        String nome = sc.nextLine().trim();
        System.out.print("Quantidade: ");
        int quantidade = lerInt(sc);

        if (nome.isBlank() || quantidade < 1) {
            System.out.println("Dados inválidos! Solicitação cancelada.");
            return;
        }

        adicionarPeca(nome, quantidade, 0, "A definir", "A definir", atendimento);

        System.out.println("Solicitação registrada! O chefe vai informar valor e previsão de chegada.");
        System.out.println("O atendimento " + atendimento + " ficou como: Aguardando Peça");
    }

    public static void historicoFuncionario(String nomeFuncionario) {
        boolean encontrado = false;

        System.out.println("\n=== MEU HISTORICO ===");
        System.out.println("Funcionário: " + nomeFuncionario);

        for (int i = 0; i < quantidadeServicos; i++) {
            if (funcionariosServicos[i] != null &&
                    funcionariosServicos[i].equalsIgnoreCase(nomeFuncionario)) {
                int atendimento = numeroAtendimento[i];
                int posicao = atendimento - 1;

                if (posicao < 0 || posicao >= totalAtendimentos) {
                    continue;
                }

                encontrado = true;

                System.out.println("\n----------------------------");
                System.out.println("Serviço: " + descricaoServicos[i]);
                System.out.println("Atendimento: " + atendimento);
                System.out.println("Data: " + datas[posicao]);
                System.out.println("Placa: " + placasAtendimento[posicao]);
                System.out.println("Problema: " + problemas[posicao]);
                System.out.println("Status: " + status[posicao]);

                for (int v = 0; v < totalVeiculos; v++) {
                    if (placasVeiculo[v] != null &&
                            placasVeiculo[v].equalsIgnoreCase(placasAtendimento[posicao])) {
                        System.out.println("Veículo: " + marcas[v] + " " + modelos[v]);
                        System.out.println("Ano: " + anos[v]);
                        break;
                    }
                }
            }
        }

        if (!encontrado) {
            System.out.println("\nNenhum serviço encontrado para este funcionário.");
        }

        System.out.println("----------------------------");
    }

    public static boolean atendimentoDoFuncionario(int numero) {
        for (int i = 0; i < quantidadeServicos; i++) {
            if (numeroAtendimento[i] == numero && funcionariosServicos[i].equalsIgnoreCase(funcionarioLogado)) {
                return true;
            }
        }
        return false;
    }

    public static boolean atendimentoEncerrado(int numero) {
        String situacao = status[numero - 1];
        return situacao.equals("Entregue") || situacao.equals("Cancelado") ||
                situacao.equals("Concluído") || situacao.equals("Finalizado");
    }

    static void mostrarResumo(int i) {
        System.out.println("\nAtendimento " + (i + 1));
        System.out.println("Placa: " + placasAtendimento[i]);
        System.out.println("Data de Entrada: " + datas[i]);
        System.out.println("Problema Relatado: " + problemas[i]);
        System.out.println("Status: " + status[i]);
    }

    static int pedirAtendimento(Scanner sc) {
        if (totalAtendimentos == 0) {
            System.out.println("Nenhum atendimento registrado!");
            return 0;
        }
        System.out.print("Numero do atendimento: ");
        int numero = lerInt(sc);
        if (numero < 1 || numero > totalAtendimentos) {
            System.out.println("Atendimento não existe!");
            return 0;
        }
        if (!funcionarioLogado.isBlank() && !atendimentoDoFuncionario(numero)) {
            System.out.println("Esse atendimento não está atribuído a você!");
            return 0;
        }
        return numero;
    }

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

        totalPecas++;

        status[atendimento - 1] = "Aguardando Peça";
    }

    static void registrarPecaDoServico(String nome, double valor, boolean disponivel, int atendimento, int servico, int posicaoPeca) {
        if (totalPecas >= LIMITE) {
            System.out.println("Limite de Peças atingido! A Peça " + nome + " não entrou no Gerenciar Peças.");
            return;
        }

        if (atendimentoEncerrado(atendimento)) {
            System.out.println("Atendimento encerrado. A Peça " + nome + " não entrou no Gerenciar Peças.");
            return;
        }

        if (disponivel) {
            pecaNome[totalPecas] = nome;
            pecaQuantidade[totalPecas] = 1;
            pecaValor[totalPecas] = valor;
            pecaFornecedor[totalPecas] = "Estoque da oficina";
            pecaPrevisao[totalPecas] = "Já Disponível";
            pecaAtendimento[totalPecas] = atendimento;
            pecaSituacao[totalPecas] = "Recebida";
            pecaServico[totalPecas] = servico;
            pecaPosicao[totalPecas] = posicaoPeca;
            totalPecas++;
        } else {
            adicionarPeca(nome, 1, valor, "A definir", PREVISAO_PADRAO, atendimento);
            pecaServico[totalPecas - 1] = servico;
            pecaPosicao[totalPecas - 1] = posicaoPeca;
        }
    }

    static void listarPecasDoAtendimento(int atendimento, boolean admin) {
        boolean achou = false;

        for (int i = 0; i < totalPecas; i++) {
            if (pecaAtendimento[i] == atendimento && (admin || pecaServico[i] == -1 ||
                    funcionariosServicos[pecaServico[i]].equalsIgnoreCase(funcionarioLogado))) {
                mostrarPeca(i, admin);
                achou = true;
            }
        }

        if (!achou) {
            System.out.println("Nenhuma Peça para este Atendimento.");
        }
    }

    static void mostrarPeca(int i, boolean admin) {
        System.out.println("\nPeça " + (i + 1));
        System.out.println("Nome: " + pecaNome[i]);
        System.out.println("Quantidade: " + pecaQuantidade[i]);

        if (admin) {
            if (pecaValor[i] == 0) {
                System.out.println("Valor unitário: a definir");
            } else {
                System.out.printf("Valor unitário: R$ %.2f%n", pecaValor[i]);
            }
        }

        System.out.println("Fornecedor: " + pecaFornecedor[i]);
        System.out.println("Atendimento: " + pecaAtendimento[i] + " (placa " + placasAtendimento[pecaAtendimento[i] - 1] + ")");
        if (pecaServico[i] >= 0) {
            System.out.println("Serviço: " + descricaoServicos[pecaServico[i]]);
        }
        System.out.println("Previsão de chegada: " + pecaPrevisao[i]);
        System.out.println("Situação: " + pecaSituacao[i]);
    }

    static boolean temPendente(int atendimento) {
        for (int i = 0; i < totalPecas; i++) {
            if (pecaAtendimento[i] == atendimento && pecaSituacao[i].equals("Pendente")) {
                return true;
            }
        }

        return false;
    }

    static void liberarAtendimento(int atendimento) {
        if (!temPendente(atendimento) && status[atendimento - 1].equals("Aguardando Peça")) {
            status[atendimento - 1] = "Em Manutenção";
            System.out.println("O atendimento " + atendimento + " voltou para: Em Manutenção");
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
