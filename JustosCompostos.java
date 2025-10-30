package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa calcula o valor resgatado de uma aplicação financeira
 * com base no capital aplicado, o número de dias, e a taxa de juros diária.
 */
public class JustosCompostos {
    public static void main(String[] args) {
        // Scanner para entradas do usuário
        Scanner ler = new Scanner(System.in);

        // Declaração de variáveis
        double capitalApl, nDias, taxaD, rendimento, impostoR, valorRes;

        // Solicita o capital aplicado
        System.out.println("Digite o capital aplicado: ");
        capitalApl = ler.nextDouble();

        // Solicita o número de dias da aplicação
        System.out.println("Digite o número de dias aplicado: ");
        nDias = ler.nextDouble();

        // Solicita a taxa de juros diária
        System.out.println("Digite a taxa Diária: ");
        taxaD = ler.nextDouble();

        // Calcula o rendimento
        rendimento = capitalApl * (taxaD / 100) * nDias; // Rendimento bruto

        // Calcula o imposto retido (15% do rendimento)
        impostoR = rendimento * 0.15;

        // Calcula o valor final resgatado (descontando imposto e taxa fixa de R$ 10)
        valorRes = ((capitalApl + rendimento) - impostoR) - 10;

        // Exibe o valor resgatado com duas casas decimais
        System.out.printf("Valor resgatado: R$ %.2f\n", valorRes);

        // Fecha o Scanner
        ler.close();
    }
}