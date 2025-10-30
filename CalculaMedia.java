package etapa1;

import java.util.Scanner;

// Autor: Carlos Lucas Amaral Guimarães
// Função: Este programa calcula a média ponderada de três notas com pesos diferentes.

public class CalculaMedia {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double n1, n2, n3, med, total; // Variáveis para armazenar as notas e a média

        System.out.println("Digite a nota 1: "); // Solicita a primeira nota ao usuário
        n1 = teclado.nextDouble(); // Lê a primeira nota

        System.out.println("Digite a nota 2: "); // Solicita a segunda nota ao usuário
        n2 = teclado.nextDouble(); // Lê a segunda nota

        System.out.println("Digite a nota 3: "); // Solicita a terceira nota ao usuário
        n3 = teclado.nextDouble(); // Lê a terceira nota

        // Cálculo da média ponderada
        total = (n1 * 2) + (n2 * 3) + (n3 * 5);
        med = total / 10;

        System.out.printf("A média ponderada é %.1f:\n", med); // Exibe a média ponderada

        teclado.close(); // Fecha o Scanner
    }
}
