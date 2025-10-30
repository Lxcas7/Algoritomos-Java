package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa calcula o valor de f(x) com base no valor de X inserido
 */
public class ValordeFx2 {
    public static void main(String[] args) {
        // Cria um objeto Scanner para capturar a entrada do usuário
        Scanner ler = new Scanner(System.in);

        // Declaração das variáveis
        double x, fx;

        // Solicita ao usuário o valor de X
        System.out.println("Insira o valor de X");
        x = ler.nextDouble();

        // Calcula o valor de f(x) com base no valor de X
        if (x < 4) {
            // f(x) = (5x + 3) / raiz(16 - x^2) quando x < 4
            fx = (5 * x + 3) / Math.sqrt(16 - Math.pow(x, 2));
        } else if (x == 4) {
            // f(x) = 0 quando x = 4
            fx = 0;
        } else {
            // f(x) = (5x + 3) / raiz(x^2 - 16) quando x > 4
            fx = (5 * x + 3) / Math.sqrt(Math.pow(x, 2) - 16);
        }

        // Imprime o valor calculado de f(x)
        System.out.println("O valor de f(x) é " + fx);

        //Fecha Scanner
        ler.close();
    }
}
