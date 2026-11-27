import java.util.Scanner;

public class ExercicioControle03 {
    public static void main(String[] args) {
        
        var scanner = new Scanner(System.in);

        System.out.println("Informe um número: ");
        int numero1 = scanner.nextInt();

        System.out.println("Informe um segundo número maior que o primeiro: ");
        int numero2 = scanner.nextInt();

        while (numero1 >= numero2) {
            System.out.println("Opção inválida. Informe um segundo número maior que o primeiro: ");
            numero2 = scanner.nextInt();
        } 

        System.out.println("Escolha uma opção:\n1 - Par\n2 - Ímpar");
        int opcao = scanner.nextInt();

        while (opcao != 1 && opcao != 2) {
            System.out.println("Opção inválida. Escolha uma opção:\n1 - Par\n2 - Ímpar");
            opcao = scanner.nextInt();
        }

        // Define qual resto da divisão por 2 estamos procurando (0 para par, 1 para ímpar)
        int restoEsperado = (opcao == 1) ? 0 : 1;

        System.out.println("\nResultado em ordem decrescente:");
        for (int i = numero2; i >= numero1; i--) {
            if (Math.abs(i % 2) == restoEsperado) {
                System.out.println(i);
            }
        }
        
        scanner.close();
    }
}
