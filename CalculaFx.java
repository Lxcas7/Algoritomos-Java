package etapa1;

import java.util.Scanner;

// Autor: Carlos Lucas Amaral Guimarães
// Função: Este programa recebe um valor X do usuário, calcula a função matemática f(x) = x^3 + 4x + 10 e exibe o resultado.

public class CalculaFx {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in); // Scanner para entrada de dados
        long x, fx; // Variáveis inteiras do tipo long para suportar valores grandes

        System.out.println("Digite o valor de X"); // Solicita ao usuário o valor de X
        x = teclado.nextLong(); // Lê o valor digitado pelo usuário

        // Cálculo da função f(x) = x^3 + 4x + 10
        // Math.pow(x,3) calcula x elevado à terceira potência
        // Como Math.pow retorna um double, é necessário converter para long
        fx = (long) (Math.pow(x, 3) + 4 * x + 10);

        System.out.println("O valor da função é: " + fx); // Exibe o resultado do cálculo

        teclado.close(); // Fecha o Scanner
    }
}
