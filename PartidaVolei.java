package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa simula a pontuação de uma partida de vôlei com base nos sets ganhos por duas equipes.
 */
public class PartidaVolei {
    public static void main(String[] args) {
        // Scanner para entradas do usuário
        Scanner ler = new Scanner(System.in);

        // Declaração de variáveis
        int setsGanhos1, setsGanhos2, pontos1 = 0, pontos2 = 0;
        String equipe1, equipe2;

        // Captura o nome e sets ganhos pela equipe 1
        System.out.println("Nome da Equipe 1:");
        equipe1 = ler.nextLine();
        System.out.println("Sets Ganhos:");
        setsGanhos1 = ler.nextInt();
        ler.nextLine(); // Consumir quebra de linha

        // Captura o nome e sets ganhos pela equipe 2
        System.out.println("Nome da Equipe 2:");
        equipe2 = ler.nextLine();
        System.out.println("Sets Ganhos:");
        setsGanhos2 = ler.nextInt();

        // Validação de pontuação
        if ((setsGanhos1 > 3 || setsGanhos2 > 3) || (setsGanhos1 < 0 || setsGanhos2 < 0) || (setsGanhos1 == setsGanhos2)) {
            System.out.println("Erro: Não é possível terminar uma partida de vôlei empatada ou com valores inválidos.");
            return; // Interrompe a execução do programa
        }

        // Determina os pontos baseados no resultado dos sets
        if (setsGanhos1 > setsGanhos2) {
            if (setsGanhos1 == 3 && setsGanhos2 == 2) {
                pontos1 = 2;
                pontos2 = 1;
            } else {
                pontos1 = 3;
                pontos2 = 0;
            }
        } else if (setsGanhos2 > setsGanhos1) {
            if (setsGanhos2 == 3 && setsGanhos1 == 2) {
                pontos2 = 2;
                pontos1 = 1;
            } else {
                pontos2 = 3;
                pontos1 = 0;
            }
        }

        // Exibe os resultados para ambas as equipes
        System.out.println("\nEquipe 1: " + equipe1 +
                "\nSets equipe: " + setsGanhos1 +
                "\nPontos " + equipe1 + ": " + pontos1);

        System.out.println("\nEquipe 2: " + equipe2 +
                "\nSets equipe: " + setsGanhos2 +
                "\nPontos " + equipe2 + ": " + pontos2);

        // Fecha o Scanner
        ler.close();
    }
}
