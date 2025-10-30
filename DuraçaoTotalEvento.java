package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa calcula a duração de um evento em horas e minutos.
 */
public class DuraçaoTotalEvento {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        // Declaração de variáveis
        int horaIN, minIN, horaFN, minFN, inMIN, fimMin, durac, min, hs;

        // Entrada de dados
        System.out.println("Hora Inicial: ");
        horaIN = ler.nextInt();
        System.out.println("Minuto Inicial: ");
        minIN = ler.nextInt();
        System.out.println("Hora Final: ");
        horaFN = ler.nextInt();
        System.out.println("Minuto Final: ");
        minFN = ler.nextInt();

        // Conversão de horas e minutos em minutos totais
        inMIN = (horaIN * 60) + minIN;
        fimMin = (horaFN * 60) + minFN;

        // Cálculo da duração em minutos
        durac = fimMin - inMIN;

        // Conversão da duração para horas e minutos
        min = durac % 60;
        hs = durac / 60;

        // Exibição do resultado
        System.out.println(hs + " hs " + min + " min ");

        // Fecha o Scanner
        ler.close();
    }
}
