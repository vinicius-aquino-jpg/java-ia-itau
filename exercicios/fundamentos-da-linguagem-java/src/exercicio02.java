/*
Escreva um código que receba o tamanho do lado de um quadrado, calcule sua área e exiba na tela

fórmula: área=lado X lado
 */

import java.util.Scanner;

public class exercicio02 {
    public static void main(String[] args) {

        var scanner = new Scanner(System.in);

        System.out.println("Informe o lado do quadrado para calcular a área: ");
        int lado = scanner.nextInt();
        int area = lado * lado;
        System.out.println("A área do quadrado é de: " + area);

        scanner.close();
    }
    
}
