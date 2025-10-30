package etapa1;

import java.util.Scanner;
/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Calcula o valor da multa sobre um imposto com base nos dias de atraso.
 */
public class CalculadoraMultaAtraso {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int dias;
        double percent = 0, imposto;

        System.out.println("Digite o valor do imposto:");
        imposto = ler.nextDouble();
        System.out.println("Dias de atraso:");
        dias = ler.nextInt();
        ler.close();

        switch (dias) {
            case 1, 2, 3, 4, 5 -> percent = 0;
            case 6, 7, 8 -> percent = imposto * 0.02;
            case 9, 10 -> percent = (imposto * 0.10) + (imposto * (dias * 0.005));
            default -> percent = (imposto * 1.50) + (dias);
        }
        System.out.printf("Multa a ser paga: R$ %.0f" ,percent);
    }
}