package etapa1;

import java.util.Scanner;
/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Calcula a média de três notas e atribui um conceito (A, B, C, D, E) com base na média.
 */
public class CalculadoraConceitoMedia {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int nota1,nota2,nota3,notaF,med;
        String conceito = "";

        System.out.println("Digite a nota 1:");
        nota1 = ler.nextInt();
        System.out.println("Digite a nota 2:");
        nota2 = ler.nextInt();
        System.out.println("Digite a nota 3:");
        nota3 = ler.nextInt();

        med = (nota1 + nota2 + nota3) / 3;

        switch (med) {
            case 1,2,3,4 -> conceito = "E";
            case 5,6 -> conceito = "D";
            case 7 -> conceito = "C";
            case 8 -> conceito = "B";
            case 9,10 -> conceito = "A";
        }

        System.out.println("Conceito: "+conceito);

    }
}