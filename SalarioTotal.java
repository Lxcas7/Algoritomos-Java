package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa calcula o salário total de um vendedor com base
 * em seu salário base e no total de vendas realizadas. Diferentes faixas
 * de vendas geram bonificações ou valores fixos adicionais ao salário.
 */
public class SalarioTotal {
    public static void main(String[] args) {
        // Scanner para entrada do usuário
        Scanner ler = new Scanner(System.in);

        // Declaração das variáveis
        double totalVenda, salarioBase, salarioTotal;

        // Define o salário base do vendedor
        salarioBase = 240;

        // Solicita ao usuário o total de vendas realizadas
        System.out.println("Insira o total de vendas em R$: ");
        totalVenda = ler.nextDouble();

        // Calcula o salário total com base nas vendas
        if (totalVenda > 1000 && totalVenda <= 10000) {
            // Bonificação de 10% sobre o total de vendas entre 1001 e 10000
            salarioTotal = (totalVenda * 10) / 100 + salarioBase;
        } else if (totalVenda > 10000) {
            // Bonificação fixa de R$ 1.000,00 para vendas acima de 10000
            salarioTotal = salarioBase + 1000;
        } else {
            // Salário base para vendas até R$ 1000
            salarioTotal = salarioBase;
        }

        // Imprime o salário total do vendedor formatado com duas casas decimais
        System.out.printf("Salário Total: R$ %.2f%n", salarioTotal);

        // Fecha Scanner
        ler.close();
    }
}
