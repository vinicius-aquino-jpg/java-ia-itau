import java.util.Scanner;

public class exercicio04 {
    public static void main(String[] args) {
        
        var scanner = new Scanner(System.in);
        System.out.println("Digite a idade da pessoa mais velha: ");
        int velho = scanner.nextInt();
        System.out.println("Digite a idade da pessoa mais nova: ");
        int nova = scanner.nextInt();
        int diferenca = velho - nova;
        System.out.printf("A diferença de idade é de %s ano(s).", diferenca);

        scanner.close();
    }
}
