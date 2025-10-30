package etapa1;

import java.util.Scanner;
/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Faz 5 perguntas (S/N) para uma investigação criminal e classifica o indivíduo (Inocente, Suspeito, Cúmplice, Assassino) com base no número de respostas 'Sim'.
 */
public class InvestigacaoCriminal {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int respostasInt = 0;
        String respostasStr;

        System.out.println("Responde S para sim e N para não");


        System.out.println("Telefonou para a vítima? ");
        respostasStr = ler.nextLine();
        if (respostasStr.equalsIgnoreCase("S")) {
            respostasInt++;
        } else if (!respostasStr.equalsIgnoreCase("N")) {
            System.out.println("Resposta Inválida");
            return;

        }

        System.out.println("Esteve no local do crime? ");
        respostasStr = ler.nextLine();
        if (respostasStr.equalsIgnoreCase("S")) {
            respostasInt++;
        } else if (!respostasStr.equalsIgnoreCase("N")) {
            System.out.println("Resposta Inválida");
            return;

        }

        System.out.println("Mora perto da vítima?");
        respostasStr = ler.nextLine();
        if (respostasStr.equalsIgnoreCase("S")) {
            respostasInt++;
        } else if (!respostasStr.equalsIgnoreCase("N")) {
            System.out.println("Resposta Inválida");
            return;

        }

        System.out.println("Devia para a vítima? ");
        respostasStr = ler.nextLine();
        if (respostasStr.equalsIgnoreCase("S")) {
            respostasInt++;
        } else if (!respostasStr.equalsIgnoreCase("N")) {
            System.out.println("Resposta Inválida");
            return;

        }

        System.out.println("Já trabalhou com a vítima? ");
        respostasStr = ler.nextLine();
        if (respostasStr.equalsIgnoreCase("S")) {
            respostasInt++;
        } else if (!respostasStr.equalsIgnoreCase("N")) {
            System.out.println("Resposta Inválida");
            return;
        }
        ler.close();


        switch (respostasInt) {
            case 2 -> System.out.println("Suspeita");
            case 3, 4 -> System.out.println("Cúmplice");
            case 5 -> System.out.println("Assassino");
            default -> System.out.println("Inocente");


        }


    }
}