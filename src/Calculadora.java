import java.util.Scanner;

/**
 * Classe Calculadora
 */
public class Calculadora {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcao;
        char continuar;

        System.out.println("=== CALCULADORA SIMPLES ===");

        // Loop principal do programa
        do {
            // Solicita os números ao usuário
            System.out.print("\nDigite o primeiro número: ");
            double num1 = scanner.nextDouble();

            System.out.print("Digite o segundo número: ");
            double num2 = scanner.nextDouble();

            // EXIBE O MENU
            exibirMenu();

            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            boolean operacaoRealizada = false;

            // MENU DE OPÇÕES
            switch (opcao) {
                case 1:
                    System.out.printf("Resultado: %.2f\n", somar(num1, num2));
                    mensagemSucesso();
                    operacaoRealizada = true;
                    break;

                case 2:
                    System.out.printf("Resultado: %.2f\n", subtrair(num1, num2));
                    mensagemSucesso();
                    operacaoRealizada = true;
                    break;

                case 3:
                    System.out.printf("Resultado: %.2f\n", multiplicar(num1, num2));
                    mensagemSucesso();
                    operacaoRealizada = true;
                    break;

                case 4:
                    if (num2 == 0) {
                        System.out.println("Erro: divisão por zero não é permitida!");
                    } else {
                        System.out.printf("Resultado: %.2f\n", dividir(num1, num2));
                        mensagemSucesso();
                        operacaoRealizada = true;
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

            // PERGUNTA SE DESEJA CONTINUAR
            if (operacaoRealizada) {
                System.out.print("\nDeseja realizar outro cálculo? (S/N): ");
                continuar = scanner.next().toUpperCase().charAt(0);

                if (continuar != 'S') {
                    opcao = 0;
                }
            }

        } while (opcao != 0);

        scanner.close();
        System.out.println("Programa finalizado.");
    }

    // Método para exibir o menu
    public static void exibirMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1 - Somar");
        System.out.println("2 - Subtrair");
        System.out.println("3 - Multiplicar");
        System.out.println("4 - Dividir");
        System.out.println("0 - Sair");
    }

    // Métodos das operações
    public static double somar(double a, double b) {
        return a + b;
    }

    public static double subtrair(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        return a / b;
    }

    // Mensagem personalizada
    public static void mensagemSucesso() {
        System.out.println("Operação realizada com sucesso!");
    }
}
