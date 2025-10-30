package etapa1;

import java.util.Scanner;

// Autor: Carlos Lucas Amaral Guimarães
// Função: Este programa calcula a área e o volume de uma esfera a partir do raio informado pelo usuário.

public class CalculaAreaVolumeEsfera {
    public static void main(String[] args) {
        double r, area, volume;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite o valor do Raio: "); // Solicita o valor do raio ao usuário
        r = teclado.nextDouble();

        // Fórmula da área da superfície da esfera: A = 4 * PI * r^2
        area = 4 * Math.PI * Math.pow(r, 2);

        // Fórmula do volume da esfera: V = (4/3) * pi * r^3
        volume = (4.0 / 3.0) * Math.PI * Math.pow(r, 3);

        teclado.close(); // Fecha o Scanner

        System.out.println("Área da esfera: " + area); // Exibe a área calculada
        System.out.printf("O Volume: %.1f", volume); // Exibe o volume formatado com uma casa decimal
    }
}
