import java.util.Scanner;

public class FiapBankAtm {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.print("Digite seu nome completo: ");
        String nomeCompleto = scanner.nextLine().trim();

        String primeiroNome = nomeCompleto.split(" ")[0];
        System.out.println("Bem-vindo, " + primeiroNome + "!");


        String senha;
        String regexSenha = "^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()\\-_+=?><]).{8,}$";


        while (true) {
            System.out.print("Cadastre uma senha forte: ");
            senha = scanner.nextLine();

            if (senha.matches(regexSenha)) {
                System.out.println("Senha cadastrada com sucesso!");
                break;
            } else {
                System.out.println("Senha fraca! Tente novamente.");
            }
        }


        int tentativas = 0;
        boolean acessoLiberado = false;


        while (tentativas < 3) {
            System.out.print("Digite sua senha: ");
            String senhaDigitada = scanner.nextLine();


            if (senha.equals(senhaDigitada)) {
                acessoLiberado = true;
                break;
            } else {
                tentativas++;
                System.out.println("Senha incorreta! Tentativa " + tentativas + "/3");
            }
        }

        if (!acessoLiberado) {
            System.out.println("ACESSO BLOQUEADO");
            return;
        }


        double saldo = 0.0;
        int opcao = 0;


        while (opcao != 4) {
            System.out.println("\n=== MENU ===");
            System.out.println("[1] Consultar Saldo");
            System.out.println("[2] Fazer Depósito");
            System.out.println("[3] Fazer Saque");
            System.out.println("[4] Sair");
            System.out.print("Escolha uma opção: ");


            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); // limpar buffer


                switch (opcao) {

                    case 1:
                        System.out.printf("Saldo atual: R$ %.2f%n", saldo);
                        break;

                    case 2:
                        System.out.print("Digite o valor do depósito: ");
                        double valorDeposito = scanner.nextDouble();
                        scanner.nextLine();

                        if (valorDeposito <= 0) {
                            System.out.println("Valor inválido!");
                        } else {
                            saldo += valorDeposito;
                            System.out.println("Depósito realizado!");
                        }
                        break;

                    case 3:
                        System.out.print("Digite o valor do saque: ");
                        double valorSaque = scanner.nextDouble();
                        scanner.nextLine();

                        if (valorSaque <= 0) {
                            System.out.println("Valor inválido!");
                        } else if (valorSaque > saldo) {
                            System.out.println("Saldo insuficiente!");
                        } else {
                            saldo -= valorSaque;
                            System.out.println("Saque realizado!");
                        }
                        break;

                    case 4:
                        System.out.println("O FIAP Bank agradece sua preferência!");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (Exception e) {
                System.out.println("Entrada inválida!");
                scanner.nextLine(); // limpa erro
            }
        }

        scanner.close();
    }
}