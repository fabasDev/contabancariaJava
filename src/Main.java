import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nomeBoasVindas = "Fabrício";
        String nomeCompleto = "Fabrício Castilho Gabriel Buelta";
        String tipoDeConta = "Corrente";
        double saldo = 2500;
        double investido = 5000;
        int opcaoEscolhida = 1;
        int senha = 1234;

        System.out.println("Digite sua senha para entrar no banco: ");
        int senhaDigitada = scanner.nextInt();

        while (senhaDigitada != senha) {
            System.out.println("Senha incorreta, tente novamente...");
            senhaDigitada = scanner.nextInt();
        }

        while (opcaoEscolhida != 5) {
            System.out.println("Bem vindo " + nomeBoasVindas + "!");
            System.out.println("1- Acessar status da conta");
            System.out.println("2- Registrar entradas (ganhos)");
            System.out.println("3- Registrar saídas (gastos)");
            System.out.println("4- Adicionar investimento");
            System.out.println("5- Sair");
            System.out.println("Escolha uma opção de 1 a 5:");
            opcaoEscolhida = scanner.nextInt();

            if (opcaoEscolhida <= 0 || opcaoEscolhida > 5) {
                System.out.println("Opção inválida, tente novamente\n");

            } else if (opcaoEscolhida == 1) {
                System.out.println("\n***********************************************************\n");
                System.out.println("Nome: " + nomeCompleto);
                System.out.println("Tipo de conta: " + tipoDeConta);
                System.out.println("Saldo atual: " + saldo + " Reais");
                System.out.println("Valor investido:" + investido + " Reais");
                if (saldo < 0) {
                    System.out.println("\nVOCÊ ESTA NEGATIVADO!!!!");
                }
                System.out.println("\n***********************************************************");

            } else if (opcaoEscolhida == 2) {
                System.out.println("Qual valor da entrada?");
                double valorEntrada = scanner.nextDouble();
                if (valorEntrada > 0) {
                saldo += valorEntrada;
                } else {
                    System.out.println("Valor da entrada deve ser maior que 0\n");
                }

            } else if (opcaoEscolhida == 3) {
                System.out.println("Qual valor da saída?");
                double valorSaida = scanner.nextDouble();
                if (valorSaida > 0) {
                    saldo -= valorSaida;
                } else {
                    System.out.println("O valor da saída deve ser inserido positivo e diferente de 0\n");
                }

            } else if (opcaoEscolhida == 4) {
                System.out.println("Quanto você deseja investir?");
                double novoInvestimento = scanner.nextDouble();
                if (novoInvestimento > saldo) {
                    System.out.println("Não é possível fazer essa operação, pois o valor do investimento é maior que o saldo.\n");

                } else if (novoInvestimento <= 0) {
                    System.out.println("Não é possível realizar a operação, pois o valor é menor ou igual a 0\n");

                } else {
                    saldo -= novoInvestimento;
                    investido += novoInvestimento;
                }

            } else if (opcaoEscolhida == 5) {
                System.out.println("\nEncerrando programa...");
                break;

            }

        }

    }

}