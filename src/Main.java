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

        if (senhaDigitada == senha) {

        while (opcaoEscolhida > 0 && opcaoEscolhida < 4) {
            System.out.println("Bem vindo " + nomeBoasVindas + "!");
            System.out.println("1- Acessar status da conta");
            System.out.println("2- Adicionar transação");
            System.out.println("3- Adicionar investimento");
            System.out.println("4- Sair");
            System.out.println("Escolha uma opção de 1 a 4:");
            opcaoEscolhida = scanner.nextInt();

            if (opcaoEscolhida <= 0 || opcaoEscolhida > 4) {
                System.out.println("Opção inválida");

            } else if (opcaoEscolhida == 1) {
                System.out.println("\n***********************************************************");
                System.out.println("Nome: " + nomeCompleto);
                System.out.println("Tipo de conta: " + tipoDeConta);
                System.out.println("Seu saldo atual disponível para uso é: " + saldo + " Reais");
                System.out.println("Você tem, atualmente, " + investido + " Reais investidos");
                System.out.println("\n***********************************************************");

            } else if (opcaoEscolhida == 2) {
                System.out.println("Qual valor da sual transação? (não se esqueça do sinal de + e -)");
                double valorTransacao = scanner.nextDouble();
                saldo += valorTransacao;

            } else if (opcaoEscolhida == 3) {
                System.out.println("Quanto você deseja investir?");
                double novoInvestimento = scanner.nextDouble();
                investido += novoInvestimento;

            } else if (opcaoEscolhida == 4) {
                System.out.println("\nEncerrando programa...");
                break;

            }

        }

        } else {
            System.out.println("\nSenha incorreta, tente novamente...");
        }
    }
}