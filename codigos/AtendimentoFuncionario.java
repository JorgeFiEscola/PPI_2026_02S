import menu;

package codigos;
static void listarAtendimentos() {

        if (menu.totalAtendimentos == 0) {
            System.out.println("Nenhum atendimento registrado!");
        } else {
            for (int i = 0; i < menu.totalAtendimentos; i++) {
                mostrarResumo(i);
            }
        }
    }

    // mostra os dados principais de um atendimento (i é a posição no vetor)
    static void mostrarResumo(int i) {
        System.out.println("\nAtendimento " + (i + 1));
        System.out.println("Placa: " + menu.placasAtendimento[i]);
        System.out.println("Data de entrada: " + menu.datas[i]);
        System.out.println("Problema relatado: " + menu.problemas[i]);
        System.out.println("Status: " + menu.status[i]);
    }

    static void consultarDetalhes(Scanner sc) {

        int numero = pedirAtendimento(sc);
        if (numero == 0) {
            return;
        }

        int i = numero - 1;

        mostrarResumo(i);

        // veículo: procura a placa no cadastro de veículos
        boolean achouVeiculo = false;

        for (int v = 0; v < menu.totalVeiculos; v++) {
            if (menu.placasVeiculo[v].equalsIgnoreCase(menu.placasAtendimento[i])) {
                System.out.println("\n-- Veiculo --");
                System.out.println("Marca: " + menu.marcas[v]);
                System.out.println("Modelo: " + menu.modelos[v]);
                System.out.println("Ano: " + menu.anos[v]);
                System.out.println("Quilometragem: " + menu.quilometragens[v]);
                System.out.println("Cliente: " + menu.donos[v]);
                achouVeiculo = true;
            }
        }

        if (!achouVeiculo) {
            System.out.println("\nVeiculo nao encontrado no cadastro de veiculos.");
        }

        // serviços cadastrados para esse atendimento
        System.out.println("\n-- Servicos --");
        boolean achouServico = false;

        for (int s = 0; s < menu.quantidadeServicos; s++) {
            if (menu.numeroAtendimento[s] == numero) {
                System.out.println("Servico: " + menu.descricaoServicos[s]);
                achouServico = true;
            }
        }

        if (!achouServico) {
            System.out.println("Nenhum servico cadastrado.");
        }

        // peças desse atendimento (false = sem mostrar valor)
        System.out.println("\n-- Pecas --");
        Pecas.listarPecasDoAtendimento(numero, false);

        // observações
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

        for (int i = 0; i < menu.totalAtendimentos; i++) {
            if (menu.placasAtendimento[i].equalsIgnoreCase(placa)) {
                mostrarResumo(i);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum atendimento encontrado para essa placa!");
        }
    }

    // ==================== ATUALIZAR STATUS ====================
    // O funcionário só muda para: Em manutencao, Em teste ou Pronto para entrega
    // (Entregue é só do chefe, e Aguardando peca muda sozinho quando uma peça é solicitada)
    static void atualizarStatus(Scanner sc) {

        int numero = pedirAtendimento(sc);
        if (numero == 0) {
            return;
        }

        int i = numero - 1;

        if (menu.status[i].equals("Entregue")) {
            System.out.println("Atendimento ja entregue. So o chefe pode alterar.");
            return;
        }

        // enquanto tiver peça pendente o atendimento continua aguardando
        if (Pecas.temPendente(numero)) {
            System.out.println("Esse atendimento tem peca pendente. O status volta sozinho quando o chefe marcar a peca como recebida.");
            return;
        }

        System.out.println("Status atual: " + menu.status[i]);
        System.out.println("1 - Em manutencao");
        System.out.println("2 - Em teste");
        System.out.println("3 - Pronto para entrega");
        System.out.println("0 - Cancelar");
        System.out.print("Escolha: ");
        int opcao = menu.lerInt(sc);

        if (opcao == 1) {
            menu.status[i] = "Em manutencao";
            System.out.println("Status atualizado para: " + menu.status[i]);
        } else if (opcao == 2) {
            menu.status[i] = "Em teste";
            System.out.println("Status atualizado para: " + menu.status[i]);
        } else if (opcao == 3) {
            menu.status[i] = "Pronto para entrega";
            System.out.println("Status atualizado para: " + menu.status[i]);
        } else if (opcao == 0) {
            System.out.println("Alteracao cancelada.");
        } else {
            System.out.println("Opcao invalida!");
        }
    }

    // ==================== OBSERVAÇÕES ====================
    static void registrarObservacao(Scanner sc) {

        int numero = pedirAtendimento(sc);
        if (numero == 0) {
            return;
        }

        int i = numero - 1;

        // cada atendimento guarda até 10 observações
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

    // ==================== PEÇAS ====================
    static void solicitarPeca(Scanner sc) {

        int numero = pedirAtendimento(sc);
        if (numero == 0) {
            return;
        }

        // quem guarda a peça é a classe Pecas
        Pecas.solicitarPeca(sc, numero);
    }

    // ==================== AUXILIAR ====================
    // Pergunta o número do atendimento e confere se ele existe
    // Devolve o número, ou 0 se for inválido
    static int pedirAtendimento(Scanner sc) {

        if (menu.totalAtendimentos == 0) {
            System.out.println("Nenhum atendimento registrado!");
            return 0;
        }

        System.out.print("Numero do atendimento: ");
        int numero = menu.lerInt(sc);

        if (numero < 1 || numero > menu.totalAtendimentos) {
            System.out.println("Atendimento nao existe!");
            return 0;
        }

        return numero;
    }

