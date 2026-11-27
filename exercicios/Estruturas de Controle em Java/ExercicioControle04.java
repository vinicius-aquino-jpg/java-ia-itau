/*
Escreva um código onde o usuário informa um número inicial, posteriormente irá informar outros N números, a execução do código irá continuar até que o número informado dividido pelo primeiro número tenha resto diferente de 0 na divisão, números menores que o primeiro número devem ser ignorados
*/

import java.util.Scanner;

public class ExercicioControle04 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.println("Informe um número: ");
        int primeiroNumero = scanner.nextInt();

        boolean isRunning = true;

        while (isRunning){
            System.out.println("Informe o próximo número até o resto da divisão pelo primeiro ser diferente de 0: ");
            int proximoNumero = scanner.nextInt();
            if (proximoNumero % primeiroNumero != 0 && proximoNumero >= primeiroNumero) {
                isRunning = false;
            } else {continue;}


        }

    }
}
