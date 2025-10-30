package etapa1;

import java.util.Scanner;

// Autor: Carlos Lucas Amaral Guimarães
// Função: Este programa calcula o salário líquido de um usuário, considerando descontos por dependentes e imposto de renda.

public class SalarioLiquido {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in); // Scanner para entrada de dados
        double salario, liquido, ir; // Variáveis para armazenar salário, valor líquido e imposto de renda
        long dependentes; // Variável para armazenar o número de dependentes

        System.out.println("Digite seu salário: "); // Solicita o salário ao usuário
        salario = teclado.nextDouble(); // Lê o salário digitado

        System.out.println("Digite o número de dependentes: "); // Solicita o número de dependentes
        dependentes = teclado.nextLong(); // Lê o número de dependentes digitado

        // Cálculo do salário líquido descontando R$ 60,00 por dependente
        liquido = salario - (dependentes * 60);

        // Cálculo do imposto de renda (15% sobre o salário líquido)
        ir = liquido * 15 / 100;

        // Exibição dos resultados
        System.out.println("Salário: R$ " + salario);
        System.out.println("Dependentes: " + dependentes);
        System.out.printf("IR: R$ %.0f", ir);

        teclado.close(); // Fecha o Scanner
    }
}
