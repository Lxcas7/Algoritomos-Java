package etapa1;

import java.util.Scanner;

// Autor: Carlos Lucas Amaral Guimarães
// Função: Este programa converte uma temperatura em Celsius para Kelvin e Fahrenheit.

public class CelsiusParaKelvin {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double c, k, fa; // Variáveis para armazenar as temperaturas

        System.out.println("Digite o valor em Celsius: "); // Solicita a temperatura em Celsius
        c = teclado.nextLong(); // Lê o valor digitado

        teclado.close(); // Fecha o Scanner

        // Conversão para Kelvin: K = C + 273
        k = c + 273;

        // Conversão para Fahrenheit: F = (C × 9 + 160) / 5
        fa = (c * 9 + (double) 160) / 5;

        // Exibição dos resultados
        System.out.println("O Valor em Kelvin: " + k);
        System.out.println("O Valor em Fahrenheit: " + fa);
    }
}
