package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa calcula o valor da multa com base na quantidade de
 * poluentes emitida por uma empresa. Valores diferentes de poluentes geram
 * multas ou isenções conforme as regras.
 */
public class ValorDaMulta {
    public static void main(String[] args) {
        // Scanner para entrada do usuário
        Scanner ler = new Scanner(System.in);

        // Declaração das variáveis
        double poluente, multa;

        // Solicita ao usuário a quantidade de poluentes emitida
        System.out.println("Insira a quantidade emitida de poluentes: ");
        poluente = ler.nextDouble();

        // Avalia a quantidade de poluentes e determina a multa
        if (poluente <= 1500) {
            // Isento de multa se os poluentes forem até 1500
            System.out.println("Isento");
        } else if (poluente > 1500 && poluente <= 3500) {
            // Multa fixa de R$ 3.000,00 se os poluentes estiverem entre 1501 e 3500
            System.out.println("Valor da Multa: R$ 3.000,00");
        } else {
            // Multa proporcional ao excesso de poluentes (5000 * quantidade)
            multa = 5000 * poluente;
            System.out.printf("Valor da Multa: R$ %.0f%n", multa);
        }

        // Fecha Scanner
        ler.close();
    }
}