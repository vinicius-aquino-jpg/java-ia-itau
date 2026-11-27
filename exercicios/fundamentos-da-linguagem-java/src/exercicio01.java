/*
Escreva um código que receba o nome e o ano de nascimento de alguém e imprima na tela a seguinte mensagem: "Olá 'Fulano' você tem 'X' anos"
*/

import java.time.LocalDate;
import java.util.Scanner;

public class exercicio01 {
    public static void main(String[] args) {
        var referenceYear = LocalDate.now().getYear();
        var scanner = new Scanner(System.in);

        System.out.println("Digite o seu nome: ");
        String name = scanner.next();
        System.out.println("Digite seu ano de nascimento: ");
        int year = scanner.nextInt();
        int age = (referenceYear - year);
        System.out.printf("Olá %s, \nvocê tem %s anos!", name, age);

        scanner.close();
        
    }
}