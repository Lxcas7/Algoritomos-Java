package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa verifica se um número inteiro fornecido pelo usuário
 * é divisível simultaneamente por 5 e 7.
 */
public class Divisivel7e5 {
    public static void main(String[] args) {
        //Scanner entrada do usuário
        Scanner ler = new Scanner(System.in);

        // Declaração da variável
        int n1;

        // Solicita ao usuário que insira um número inteiro
        System.out.println("Insira um inteiro: ");
        n1 = ler.nextInt();

        // Verifica se o número é divisível por 5 e 7 simultaneamente
        if (n1 % 5 == 0 && n1 % 7 == 0) {
            System.out.println(n1 + " é divisível simultaneamente por 5 e 7.");
        } else {
            System.out.println(n1 + " não é divisível simultaneamente por 5 e 7.");
        }

        //Scanne close
        ler.close();
    }
}