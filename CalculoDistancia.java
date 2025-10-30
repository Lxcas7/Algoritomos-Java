package etapa1;

import java.util.Scanner;

// Autor: Carlos Lucas Amaral Guimarães
// Função: Este programa calcula a distância entre dois pontos no plano cartesiano, utilizando a fórmula da distância euclidiana.

public class CalculoDistancia {
    public static void main(String[] args) {
        double x1, x2, y1, y2, dist; // Variáveis para coordenadas e distância
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite o valor de X1: "); // Entrada da coordenada X1
        x1 = teclado.nextDouble();

        System.out.println("Digite o valor de X2: "); // Entrada da coordenada X2
        x2 = teclado.nextDouble();

        System.out.println("Digite o valor de Y1: "); // Entrada da coordenada Y1
        y1 = teclado.nextDouble();

        System.out.println("Digite o valor de Y2: "); // Corrigido: Entrada da coordenada Y2
        y2 = teclado.nextDouble();

        teclado.close(); // Fecha o Scanner

        // Fórmula da distância: d = raiz(x2 - x1)^2 + (y2 - y1)^2)
        dist = Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));

        System.out.println("Distância: " + dist); // Exibe a distância calculada
    }
}
