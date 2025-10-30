package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa recebe um número inteiro de 5 dígitos como entrada,
 * separa cada um dos seus dígitos e os imprime, cada um em uma linha distinta.
 */
public class DecomposiçaoNumerica {
    public static void main(String[] args) {
        //  Scanner para entrada do usuário
        Scanner teclado = new Scanner(System.in);

        // Declaração das variáveis
        int d1, d2, d3, d4, d5, n;

        // Solicita ao usuário a entrada de um número inteiro de 5 dígitos
        System.out.println("Digite um numero inteiro de 5 digitos: ");
        n = teclado.nextInt();

        // Decomposição numérica usando divisões inteiras e restos:
        // Primeiro dígito (d1):
        // d1 = n / 10000; // Divide o número por 10000 para obter o dígito das dezenas de milhar
        d1 = n / 10000;

        // Segundo dígito (d2):
        // d2 = (n / 1000) % 10; // Divide o número por 1000 para obter os 4 primeiros dígitos e pega o resto da divisão por 10
        d2 = n / 1000 % 10;

        // Terceiro dígito (d3):
        // d3 = (n / 100) % 10; // Divide o número por 100 para obter os 3 primeiros dígitos e pega o resto da divisão por 10
        d3 = n / 100 % 10;

        // Quarto dígito (d4):
        // d4 = (n / 10) % 10; // Divide o número por 10 para obter os 2 primeiros dígitos e pega o resto da divisão por 10
        d4 = n / 10 % 10;

        // Quinto dígito (d5):
        // d5 = n % 10; // Pega o resto da divisão do número por 10 para obter o último dígito
        d5 = n % 10;

        // Imprime os dígitos individuais, cada um em uma nova linha
        System.out.println(d1 + "\n" + d2 + "\n" + d3 + "\n" + d4 + "\n" + d5);

        // Fecha o Scanner
        teclado.close();
    }
}
