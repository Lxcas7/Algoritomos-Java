package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa recebe o número de um cheque e o decompõe em
 * partes: banco, agência e sequencial.
 */
public class ValidarCheque {
    public static void main(String[] args) {
        // Cria Scanne a entrada do usuário
        Scanner teclado = new Scanner(System.in);

        // Declaração das variáveis
        int d1, d2, d3, n;

        // Solicita ao usuário a entrada do número do cheque
        System.out.println("Digite o Numero do Cheque: ");
        n = teclado.nextInt();

        // Decomposição do número do cheque:
        // Banco (d1):
        // d1 = n / 100000; // Divide o número por 100000 para obter o dígito correspondente ao banco
        d1 = n / 100000;

        // Agência (d2):
        // d2 = (n / 100) % 1000; // Divide o número por 100 para eliminar os últimos 2 dígitos e pega o resto da divisão por 1000
        d2 = n / 100 % 1000;

        // Sequencial (d3):
        // d3 = n % 1000; // Pega o resto da divisão do número por 1000 para obter os 3 últimos dígitos
        d3 = n % 1000;

        // Imprime as partes do cheque
        System.out.println("Banco: " + d1 + "\nAgência: " + d2 + "\nSequencial: " + d3);

        // Fecha o Scanner
        teclado.close();
    }
}