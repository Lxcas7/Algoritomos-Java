package etapa1;

import java.util.Scanner;
/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Solicita o nome e o número de acertos de um apostador e exibe o prêmio correspondente.
 */
public class VerificadorPremioAposta {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        String nome, premio = "";
        int acertos;

        System.out.println("Digite seu nome: ");
        nome = ler.nextLine();
        System.out.println("Quantos acertos: ");
        acertos = ler.nextInt();

        ler.close();

        switch (acertos) {
            case 1,2,3,4,5 -> premio = "Nenhum";
            case 6,7,8,9,10 -> premio = "Outro cartão";
            case 11 -> premio = "R$ 100,00";
            case 12 -> premio = "R$ 1.000,00";
            case 13 -> premio = "R$ 50.000,00";
        }

        System.out.println("Apostador: "+nome+"\n Seu premio : "+premio);




    }
}