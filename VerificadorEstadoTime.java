package etapa1;

import java.util.Scanner;
/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Solicita o nome de um time de futebol e informa a qual estado (MG, RJ, SP, RS, PE) ele pertence.
 */
public class VerificadorEstadoTime {
    public static void main(String[] args) {
        String equipes, estados ="";
        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o nome da equipe: ");
        equipes = ler.nextLine();
        ler.close();
        switch (equipes) {
            case "América", "Atlético", "Cruzeiro", "Villa Nova" -> estados = "Minas Gerais";
            case "Botafogo", "Flamengo", "Fluminense", "Vasco" -> estados = "Rio de Janeiro";
            case "Corinthians", "Palmeiras", "Santos", "São Paulo" -> estados = "São Paulo";
            case "Grêmio","Internacional","Juventude" -> estados = "Rio Grande do Sul";
            case "Náutico", "Santa Cruz", "Sport" -> estados = "Pernambuco";

        }

        System.out.println("Esse time pertence ao estado: \n"+estados);

    }
}