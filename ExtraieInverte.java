package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa extrai os dígitos de um número de quatro dígitos e os exibe na ordem inversa.
 */
public class ExtraieInverte {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        // Declaração de variáveis
        int n, n1, n2, n3, n4;

        // Entrada de dados
        System.out.println("Digite um número de 4 dígitos: ");
        n = ler.nextInt();

        // Validação do número
        if (n >= 1000 && n <= 9999) {
            System.out.println("Número válido!");
        } else {
            System.out.println("Número inválido! Deve ter 4 dígitos.");
            return;
        }

        // Extração dos dígitos
        n1 = n % 10;          // Último dígito
        n2 = (n % 100) / 10;  // Penúltimo dígito
        n3 = (n % 1000) / 100; // Antepenúltimo dígito
        n4 = n / 1000;        // Primeiro dígito

        // Fecha o Scanner
        ler.close();

        // Exibição dos dígitos na ordem inversa
        System.out.println("Dígitos na ordem inversa: " + n1 + "" + n2 + "" + n3 + "" + n4);
    }
}
