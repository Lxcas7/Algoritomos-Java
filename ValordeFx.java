package etapa1;

import java.util.Scanner;

// Autor: Carlos Lucas Amaral Guimarães
// Função: Este programa calcula o valor de f(x) usando uma função matemática específica.

public class ValordeFx {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double fx, x; // Variáveis para armazenar o valor de x e o resultado da função f(x)

        System.out.println("Digite o valor de X: "); // Solicita o valor de X ao usuário
        x = teclado.nextDouble(); // Lê o valor de X

        teclado.close(); // Fecha o Scanner

        // Cálculo da função f(x) = sqrt(((x/4 + 1)^2) + (1/5) * x)
        fx = Math.sqrt(((Math.pow((x / 4 + 1), 2)) + ((double) 1 / 5) * x));

        System.out.println("O Valor de f(X): " + fx); // Exibe o resultado da função
    }
}
