/*
Escreva um código que receba a base e a alturade um retângulo, calcule sua área e exiba na tela

fórmula: área=base X altura
*/

import java.util.Scanner;

public class exercicio03 {

    public static void main(String[] args) {
        
        var scanner = new Scanner(System.in);

        System.out.println("Digite a altura do retângulo: ");
        int altura = scanner.nextInt();
        System.out.println("Digite a largura do retângulo: ");
        int largura = scanner.nextInt();

        int area = altura * largura;
        System.out.println("A área do retângulo é de: " + area);

        scanner.close();
    }
}