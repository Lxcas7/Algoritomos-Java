package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa converte o tempo de um evento dado em segundos
 * para o formato horas, minutos e segundos.
 */
public class ConverterSengundos {
    public static void main(String[] args) {
        // Scanner para a entrada do usuário
        Scanner teclado = new Scanner(System.in);

        // Declaração das variáveis
        long seg, hor, min, eve;

        // Solicita ao usuário o tempo do evento em segundos
        System.out.println("Tempo do evento em segundos:");
        eve = teclado.nextLong();

        // Fecha o Scanner para liberar recursos
        teclado.close();

        // Conversão do tempo:
        // Horas (hor): Divide o tempo total em segundos por 3600 (60 * 60)
        hor = (eve / 60) / 60;

        // Minutos (min): Divide o tempo total em segundos por 60 e pega o resto da divisão por 60
        min = (eve / 60) % 60;

        // Segundos (seg): Pega o resto da divisão do tempo total por 60
        seg = eve % 60;

        // Imprime o tempo formatado
        System.out.println("H: " + hor + "\nMin: " + min + "\nSeg: " + seg);
    }
}
