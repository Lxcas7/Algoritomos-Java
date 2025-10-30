package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Calcula o valor final da conta de um serviço (Basic, Advanced, Premium) com base nos dias de consumo, extras e impostos da cidade.
 */
public class CalculadoraContaServico { // O nome da classe foi inserido aqui
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double extras, imposto = 0, valorFix = 0, diaria = 0, diariaValor = 0, conta, sImposto,cImposto;

        int codigoPCT, qtdDias, codgCDD;

        System.out.println("Qual seu pacote? \n Basic    |1|\n Advanced |2| \n Premium  |3| \t \n Digite o numero: ");
        codigoPCT = ler.nextInt();
        System.out.println("Consumo em dias: ");
        qtdDias = ler.nextInt();
        System.out.println("Serviços Extras: ");
        extras = ler.nextDouble();
        System.out.println("Qual sau cidade? \n Belo Horizonte |0| \n São Paulo      |1| \n Rio de Janeiro |2| \n Outras         |3| \t \nDigite o numero: ");
        codgCDD = ler.nextInt();

        switch (codigoPCT) {
            case 1 -> valorFix = 65;
            case 2 -> valorFix = 104;
            case 3 -> valorFix = 137;
        }
        switch (codigoPCT) {
            case 1 -> diaria = 1.20;
            case 2 -> diaria = 2.10;
            case 3 -> diaria = 0;
        }

        switch (codgCDD) {
            case 0 -> imposto = 0;
            case 1 -> imposto = 1;
            case 2 -> imposto = 1.5;
            case 3 -> imposto = 2;
        }

        diariaValor = diaria * qtdDias;

        if (codigoPCT == 1 && extras < 65) {
            diariaValor = 65; }

        sImposto = valorFix + diariaValor + extras;
        cImposto = sImposto * (imposto/100);
        conta = sImposto + cImposto;


        System.out.printf("Valor da Sua Conta: R$ %.2f",conta);

    }

}