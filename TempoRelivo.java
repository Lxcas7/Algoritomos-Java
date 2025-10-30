package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa calcula o tempo relativo de acordo com a teoria
 * da relatividade.
 */
public class TempoRelivo {
    public static void main(String[] args) {
        // Scanner para a entrada do usuário
        Scanner teclado = new Scanner(System.in);

        // Declaração das variáveis
        double v, t, c, T;
        c = 3 * Math.pow(10, 8); // Velocidade da luz em metros por segundo

        // Solicita ao usuário o tempo em segundos
        System.out.println("Digite o valor tempo em segundos: ");
        t = teclado.nextDouble();

        // Solicita ao usuário a velocidade em metros por segundo
        System.out.println("Digite o valor da velocidade: ");
        v = teclado.nextDouble();

        // Fecha o Scanner
        teclado.close();

        // Calcula o tempo r:
        // T = t / √(1 - (v^2 / c^2))
        T = t * (1 / Math.sqrt(1 - (Math.pow(v, 2) / Math.pow(c, 2))));

        // Imprime o tempo relativo calculado com 4 casas decimais
        System.out.printf("O Tempo Relativo é: %.4f segundos%n", T);
    }
}
