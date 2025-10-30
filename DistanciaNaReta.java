package etapa1;

import java.util.Scanner;

// Autor: Carlos Lucas Amaral Guimarães
// Função: Este programa calcula a distância de um ponto até uma reta no plano cartesiano.

public class DistanciaNaReta {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double a, b, c, x, y, dist; // Variáveis para os coeficientes da reta e coordenadas do ponto

        System.out.println("Digite o valor de A"); // A da reta
        a = teclado.nextDouble();

        System.out.println("Digite o valor de B"); //  B da reta
        b = teclado.nextDouble();

        System.out.println("Digite o valor de C"); //  C da reta
        c = teclado.nextDouble();

        System.out.println("Digite o valor de X"); //  X do ponto
        x = teclado.nextDouble();

        System.out.println("Digite o valor de Y"); //  Y do ponto
        y = teclado.nextDouble();

        teclado.close(); // Fecha o Scanner

        // Fórmula da distância de um ponto (x, y) até a reta Ax + By + C = 0
        dist = ((a * x) + (b * y) + c) / Math.sqrt((Math.pow(a, 2)) + (Math.pow(b, 2)));

        System.out.println("Distância: " + dist); // Exibe a distância calculada
    }
}
