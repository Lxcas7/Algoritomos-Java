package etapa1;

import java.util.Scanner;

// Autor: Carlos Lucas Amaral Guimarães
// Função: Este programa calcula o raio de um setor circular a partir de sua área e ângulo.

public class CalculaRaio {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double setor, raio, ang, pi = 3.1416; // Variáveis para armazenar os valores do setor, raio e ângulo

        System.out.println("Digite o valor do Ângulo: "); // Solicita o valor do ângulo ao usuário
        ang = teclado.nextDouble(); // Lê o valor do ângulo

        System.out.println("Digite a Área do setor circular: "); // Solicita a área do setor
        setor = teclado.nextDouble(); // Lê o valor da área do setor

        // Cálculo do raio do setor circular
        raio = Math.sqrt((360 * setor) / (ang * pi));

        System.out.println("Raio: " + raio); // Exibe o valor do raio calculado

        teclado.close(); // Fecha o Scanner
    }
}
