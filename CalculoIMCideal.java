package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa calcula o peso mínimo e máximo recomendado
 * para uma altura especificada em metros, com base no IMC ideal (entre 20 e 25).
 */
public class CalculoIMCideal {
    public static void main(String[] args) {
        // Scanner para dados do usuário
        Scanner ler = new Scanner(System.in);

        // Declaração de variáveis
        String nome;
        double altura, pesoMin, pesoMax;

        // Solicita ao usuário a altura em metros
        System.out.println("Digite sua altura em 'M': ");
        altura = ler.nextDouble();

        // Fecha o Scanner
        ler.close();

        // Cálculo do peso mínimo e máximo recomendado
        pesoMin = 20 * Math.pow(altura, 2); // Peso mínimo baseado no IMC = 20
        pesoMax = 25 * Math.pow(altura, 2); // Peso máximo baseado no IMC = 25

        // Saída formatada dos resultados
        // %.2f: Formata os números com 2 casas decimais
        System.out.printf("Altura: %.2f metros\nPeso Mínimo: %.2f kg\nPeso Máximo: %.2f kg\n", altura, pesoMin, pesoMax);
    }
}