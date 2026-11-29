import java.util.Scanner;

public class Caixa {

    private static final int[] CEDULAS_DISPONIVEIS = {100, 50, 20, 10, 5, 2};
    private static int[] estoqueCedulas = {40, 40, 30, 30, 15, 15};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Conta[] contas = {
            new Conta("CARLOS", 154, 1450.00),
            new Conta("MARIANA", 223, 5200.00),
            new Conta("LUCAS", 359, 680.00),
            new Conta("FERNANDA", 254, 95.00),
            new Conta("RICARDO", 893, 3850.00)
        };

        while (true) {
            System.out.println("==========================================");
            System.out.println("   TERMINAL DE AUTOATENDIMENTO BANCÁRIO   ");
            System.out.println("==========================================");
            System.out.println("SELECIONE UMA OPÇÃO: ");
            System.out.println("1 - INICIAR ATENDIMENTO");
            System.out.println("2 - ENCERRAR TERMINAL");
            int op = lerInteiro(sc);

            if (op == 2) {
                System.out.println("TERMINAL ENCERRADO. OBRIGADO POR UTILIZAR NOSSOS SERVIÇOS.");
                break;
            } else if (op != 1) {
                System.out.println("OPÇÃO INVÁLIDA. TENTE NOVAMENTE.");
                esperar(2);
                limparTela();
                continue;
            }

            limparTela();

            while (true) {
                System.out.println("===== TERMINAL DE AUTOATENDIMENTO =====");
                System.out.println("SEJA BEM-VINDO AO BANCO NACIONAL.\n");
                esperar(1);

                exibirContasDisponiveis(contas);
                System.out.println("INFORME O NOME DO TITULAR: (0 PARA ENCERRAR)");
                String nomeDigitado = sc.nextLine().trim().toUpperCase();

                if (nomeDigitado.equals("0")) {
                    limparTela();
                    System.out.println("ENCERRANDO SESSÃO...");
                    esperar(2);
                    System.out.println("TERMINAL ENCERRADO.");
                    sc.close();
                    return;
                }

                if (!nomeDigitado.matches("[A-Z ]+")) {
                    System.out.println("ERRO: O NOME DO TITULAR DEVE CONTER APENAS LETRAS.");
                    esperar(2);
                    limparTela();
                    continue;
                }

                Conta contaLogada = buscarConta(contas, nomeDigitado);

                if (contaLogada == null) {
                    System.out.println("TITULAR NÃO LOCALIZADO. VERIFIQUE OS DADOS E TENTE NOVAMENTE.");
                    esperar(2);
                    limparTela();
                    continue;
                }

                System.out.println("TITULAR LOCALIZADO.");
                System.out.println("DIGITE SUA SENHA DE 3 DÍGITOS: (0 PARA ENCERRAR)");
                int senhaDigitada = lerInteiro(sc);

                if (senhaDigitada == 0) {
                    System.out.println("ENCERRANDO SESSÃO...");
                    esperar(2);
                    System.out.println("TERMINAL ENCERRADO.");
                    sc.close();
                    return;
                }

                limparTela();

                if (!contaLogada.autenticar(senhaDigitada)) {
                    System.out.println("SENHA INCORRETA. TENTE NOVAMENTE.");
                    esperar(2);
                    limparTela();
                    continue;
                }

                System.out.println("AUTENTICAÇÃO REALIZADA COM SUCESSO.");
                System.out.println("CARREGANDO DADOS DA CONTA...");
                esperar(2);
                limparTela();

                menuUsuario(sc, contaLogada, contas);
            }
        }
        sc.close();
    }

    private static void menuUsuario(Scanner sc, Conta contaLogada, Conta[] todasContas) {
        while (true) {
            System.out.println("TITULAR: " + contaLogada.getNomeTitular());
            System.out.println("SELECIONE A OPERAÇÃO DESEJADA: ");
            System.out.println("1 - CONSULTAR SALDO");
            System.out.println("2 - REALIZAR SAQUE");
            System.out.println("3 - REALIZAR DEPÓSITO");
            System.out.println("4 - REALIZAR TRANSFERÊNCIA");
            System.out.println("5 - SIMULAR RENDIMENTO");
            System.out.println("6 - TROCAR DE CONTA / SAIR");

            int opcao = lerInteiro(sc);
            limparTela();

            switch (opcao) {
                case 1:
                    System.out.println("===== CONSULTA DE SALDO =====");
                    System.out.println("TITULAR: " + contaLogada.getNomeTitular());
                    System.out.printf("SALDO DISPONÍVEL: R$ %.2f%n", contaLogada.getSaldo());
                    esperar(3);
                    limparTela();
                    break;

                case 2:
                    realizarSaque(sc, contaLogada);
                    break;

                case 3:
                    realizarDeposito(sc, contaLogada);
                    break;

                case 4:
                    realizarTransferencia(sc, contaLogada, todasContas);
                    break;

                case 5:
                    realizarSimulacao(sc);
                    break;

                case 6:
                    System.out.println("OBRIGADO POR UTILIZAR O AUTOATENDIMENTO.");
                    System.out.println("RETIRE SEU CARTÃO. FINALIZANDO SESSÃO...");
                    esperar(2);
                    limparTela();
                    return;

                default:
                    System.out.println("OPÇÃO INVÁLIDA. TENTE NOVAMENTE.");
                    esperar(2);
                    limparTela();
            }
        }
    }

    private static void realizarSaque(Scanner sc, Conta conta) {
        System.out.println("===== SAQUE EM CONTA =====");
        System.out.println("TITULAR: " + conta.getNomeTitular());
        System.out.printf("SALDO DISPONÍVEL: R$ %.2f%n", conta.getSaldo());
        System.out.println("INFORME O VALOR INTEIRO PARA SAQUE (R$): ");
        int valorSaque = lerInteiro(sc);
        limparTela();

        if (valorSaque <= 0) {
            System.out.println("OPERAÇÃO CANCELADA: O VALOR DO SAQUE DEVE SER MAIOR QUE ZERO.");
            esperar(2);
            limparTela();
            return;
        }

        if (valorSaque > conta.getSaldo()) {
            System.out.println("OPERAÇÃO CANCELADA: SALDO INSUFICIENTE.");
            esperar(2);
            limparTela();
            return;
        }

        int[] cedulasParaEntregar = new int[CEDULAS_DISPONIVEIS.length];
        int valorRestante = valorSaque;

        for (int i = 0; i < CEDULAS_DISPONIVEIS.length; i++) {
            int qtdNecessaria = valorRestante / CEDULAS_DISPONIVEIS[i];
            if (qtdNecessaria > 0) {
                int qtdUsada = Math.min(qtdNecessaria, estoqueCedulas[i]);
                cedulasParaEntregar[i] = qtdUsada;
                valorRestante -= qtdUsada * CEDULAS_DISPONIVEIS[i];
            }
        }

        if (valorRestante > 0) {
            System.out.printf("OPERAÇÃO CANCELADA: TERMINAL SEM CÉDULAS DISPONÍVEIS PARA O VALOR DE R$ %d,00.%n", valorSaque);
            esperar(3);
            limparTela();
            return;
        }

        conta.sacar(valorSaque);
        for (int i = 0; i < CEDULAS_DISPONIVEIS.length; i++) {
            estoqueCedulas[i] -= cedulasParaEntregar[i];
        }

        System.out.println("PROCESSANDO SAQUE E CONTANDO CÉDULAS...");
        esperar(2);
        limparTela();
        System.out.printf("SAQUE DE R$ %.2f REALIZADO COM SUCESSO.%n", (double) valorSaque);
        System.out.printf("SALDO ATUALIZADO: R$ %.2f%n", conta.getSaldo());
        System.out.println("\nCOMPOSIÇÃO DAS CÉDULAS DISPENSADAS:");

        for (int i = 0; i < CEDULAS_DISPONIVEIS.length; i++) {
            if (cedulasParaEntregar[i] > 0) {
                System.out.printf("R$ %d,00: %d cédula(s)%n", CEDULAS_DISPONIVEIS[i], cedulasParaEntregar[i]);
            }
        }

        esperar(3);
        limparTela();

        System.out.println("INVENTÁRIO DE CÉDULAS NO TERMINAL:");
        for (int i = 0; i < CEDULAS_DISPONIVEIS.length; i++) {
            System.out.printf("CÉDULA R$ %d,00: %d unidade(s)%n", CEDULAS_DISPONIVEIS[i], estoqueCedulas[i]);
        }
        esperar(3);
        limparTela();
    }

    private static void realizarDeposito(Scanner sc, Conta conta) {
        System.out.println("===== DEPÓSITO EM CONTA =====");
        System.out.println("TITULAR: " + conta.getNomeTitular());
        System.out.printf("SALDO DISPONÍVEL: R$ %.2f%n", conta.getSaldo());
        System.out.println("INFORME O VALOR DO DEPÓSITO (R$): ");
        double valorDeposito = lerDouble(sc);
        limparTela();

        try {
            conta.depositar(valorDeposito);
            System.out.println("VALIDANDO ENVELOPE E PROCESSANDO DEPÓSITO...");
            esperar(2);
            limparTela();
            System.out.printf("DEPÓSITO DE R$ %.2f EFETIVADO COM SUCESSO.%n", valorDeposito);
            System.out.printf("SALDO ATUALIZADO: R$ %.2f%n", conta.getSaldo());
        } catch (IllegalArgumentException e) {
            System.out.println("OPERAÇÃO CANCELADA: " + e.getMessage());
        }

        esperar(3);
        limparTela();
    }

    private static void realizarTransferencia(Scanner sc, Conta contaOrigem, Conta[] todasContas) {
        System.out.println("===== TRANSFERÊNCIA ENTRE CONTAS =====");
        System.out.println("TITULAR: " + contaOrigem.getNomeTitular());
        System.out.printf("SALDO DISPONÍVEL: R$ %.2f%n", contaOrigem.getSaldo());
        System.out.println("INFORME O NOME DO FAVORECIDO: ");
        String nomeDestino = sc.nextLine().trim().toUpperCase();

        Conta contaDestino = buscarConta(todasContas, nomeDestino);
        if (contaDestino == null) {
            System.out.println("OPERAÇÃO CANCELADA: CONTA DO FAVORECIDO NÃO ENCONTRADA.");
            esperar(2);
            limparTela();
            return;
        }

        System.out.println("INFORME O VALOR DA TRANSFERÊNCIA (R$): ");
        double valor = lerDouble(sc);
        limparTela();

        try {
            contaOrigem.transferir(contaDestino, valor);
            System.out.println("PROCESSANDO TRANSFERÊNCIA...");
            esperar(2);
            limparTela();
            System.out.printf("TRANSFERÊNCIA DE R$ %.2f PARA %s CONCLUÍDA.%n", valor, contaDestino.getNomeTitular());
            System.out.printf("SALDO ATUALIZADO: R$ %.2f%n", contaOrigem.getSaldo());
        } catch (IllegalArgumentException e) {
            System.out.println("OPERAÇÃO CANCELADA: " + e.getMessage());
        }

        esperar(3);
        limparTela();
    }

    private static void realizarSimulacao(Scanner sc) {
        System.out.println("===== SIMULADOR DE RENDIMENTO (1% A.M.) =====");
        System.out.println("INFORME O VALOR PARA APLICAÇÃO (R$): ");
        double valor = lerDouble(sc);
        System.out.println("INFORME O PRAZO EM MESES: ");
        int meses = lerInteiro(sc);
        limparTela();

        try {
            Conta simulador = new Conta("SIMULACAO", 100, 0);
            double montante = simulador.simularInvestimento(valor, meses);
            System.out.printf("VALOR APLICADO: R$ %.2f%n", valor);
            System.out.println("PRAZO: " + meses + " MES(ES)");
            System.out.printf("VALOR BRUTO ESTIMADO: R$ %.2f%n", montante);
        } catch (IllegalArgumentException e) {
            System.out.println("OPERAÇÃO CANCELADA: " + e.getMessage());
        }

        esperar(4);
        limparTela();
    }

    private static Conta buscarConta(Conta[] contas, String nome) {
        for (Conta c : contas) {
            if (c.getNomeTitular().equals(nome)) {
                return c;
            }
        }
        return null;
    }

    private static void exibirContasDisponiveis(Conta[] contas) {
        System.out.print("CONTAS CADASTRADAS PARA TESTE: [");
        for (int i = 0; i < contas.length; i++) {
            System.out.print(contas[i].getNomeTitular() + " (Senha: " + contas[i].getSenha() + ")");
            if (i < contas.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    private static int lerInteiro(Scanner sc) {
        while (true) {
            if (sc.hasNextInt()) {
                int valor = sc.nextInt();
                sc.nextLine();
                return valor;
            } else {
                System.out.println("ENTRADA INVÁLIDA: DIGITE APENAS NÚMEROS INTEIROS.");
                sc.nextLine();
            }
        }
    }

    private static double lerDouble(Scanner sc) {
        while (true) {
            if (sc.hasNextDouble()) {
                double valor = sc.nextDouble();
                sc.nextLine();
                return valor;
            } else {
                System.out.println("ENTRADA INVÁLIDA: DIGITE UM VALOR NUMÉRICO VÁLIDO.");
                sc.nextLine();
            }
        }
    }

    private static void limparTela() {
        System.out.println("\n".repeat(25));
    }

    public static void esperar(int segundos) {
        try {
            Thread.sleep(segundos * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}