package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa calcula o valor do PL Líquido (Participação nos Lucros)
 * de um funcionário com base em seu salário bruto, aplicando diferentes regras
 * para o cálculo do PL Bruto, imposto de renda devido e PL Líquido final.
 */
public class CalculaPLliquido {
    public static void main(String[] args) {
        // Scanner entrada do usuário
        Scanner ler = new Scanner(System.in);

        // Declaração das variáveis
        double plBruto, plLiquido, impostoRD, salario;

        // Solicita o valor do salário ao usuário
        System.out.println("Digite seu salário: ");
        salario = ler.nextDouble();

        // Scanner close
        ler.close();

        // Cálculo do PL Bruto, imposto de renda devido (25%) e PL Líquido
        if (salario == 300) {
            plBruto = 500 + (salario * 0.70); // Regra para salário igual a 300
            impostoRD = plBruto * 0.25; // 25% do PL Bruto
            plLiquido = plBruto - impostoRD; // PL Líquido após desconto do imposto
        } else if (salario > 300 && salario <= 1000) {
            plBruto = 200 + (salario * 0.50); // Regra para salário entre 300 e 1000
            impostoRD = plBruto * 0.25;
            plLiquido = plBruto - impostoRD;
        } else {
            plBruto = salario * 0.30; // Regra para salário acima de 1000
            impostoRD = plBruto * 0.25;
            plLiquido = plBruto - impostoRD;
        }

        // Saída formatada do resultado final
        // %.2f: Formata o número com 2 casas decimais
        System.out.printf("PL Líquido: R$ %.2f\n", plLiquido);
    }
}
