/*
Escreva um código onde o usuário entra com um número e seja gerada a tabuada de 1 até 10 desse número;
 */

import java.util.Scanner;

public class ExercicioControle01 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite um número para ter a tabuada: ");
        int numero = scanner.nextInt();

        System.out.printf("Tabuada do %s:\n", numero);

        for (int i = 1; i <= 10; i++) {
            int resultado = i * numero;
            System.out.printf("%s X %s = %s\n", numero, i, resultado);

        }

        scanner.close();

    }
    
}