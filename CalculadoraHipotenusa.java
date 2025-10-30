/*
 * Nome: Carlos Lucas Amaral Guimarães
 * Função: Solicita o valor de dois catetos e calcula a hipotenusa usando o Teorema de Pitágoras.
 */
package etapa1;

import java.util.Scanner;


public class CalculadoraHipotenusa {

    public static void main(String[] args) {
        double hipotenusa, cateto1, cateto2; // Declaração das variáveis para os catetos e hipotenusa
        Scanner teclado = new Scanner(System.in); // Scanner para entrada de dados

        System.out.print("Informe o valor do cateto 1: "); // Solicita o primeiro cateto
        cateto1 = teclado.nextDouble(); // Lê o valor do primeiro cateto

        System.out.print("Informe o valor do cateto 2: "); // Solicita o segundo cateto
        cateto2 = teclado.nextDouble(); // Lê o valor do segundo cateto

        // Calcula a hipotenusa usando o Teorema de Pitágoras
        hipotenusa = Math.sqrt(Math.pow(cateto1, 2) + Math.pow(cateto2, 2));

        System.out.println("Hipotenusa = " + hipotenusa); // Exibe o resultado da hipotenusa
        teclado.close(); // Fecha o Scanner
    }
}