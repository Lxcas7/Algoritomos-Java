package etapa1;

import java.util.Scanner;

public class CalculadoraMedia {
    // Carlos Lucas Amaral Guimarães
    // Função: Calcular a média de três números fornecidos pelo usuário

    public static void main(String[] args) {
        long n1, n2, n3, soma; // Declaração das variáveis para armazenar os números e a soma
        float media; // Variável para armazenar a média
        Scanner teclado = new Scanner(System.in); // Scanner para entrada de dados

        System.out.println("Informe um número: "); // Solicita o primeiro número
        n1 = teclado.nextLong(); // Lê o primeiro número
        System.out.println("Informe outro número:"); // Solicita o segundo número
        n2 = teclado.nextLong(); // Lê o segundo número
        System.out.println("Informe mais um número:"); // Solicita o terceiro número
        n3 = teclado.nextLong(); // Lê o terceiro número

        soma = n1 + n2 + n3; // Calcula a soma dos números
        media = (float) (soma / 3.0); // Calcula a média (divisão por 3.0 para garantir precisão)

        System.out.println("Média = " + media); // Exibe o resultado da média
        teclado.close(); // Fecha objeto Scanner
    }
}
