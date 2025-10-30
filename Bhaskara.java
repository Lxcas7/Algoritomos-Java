package etapa1;

import java.util.Scanner;

/**
 Autor: Carlos Lucas Amaral Guimarães
 Função: Este programa calcula as raízes de uma equação do segundo grau
 na forma ax^2 + bx + c, considerando os valores fornecidos pelo usuário
 para a, b e c.
 */
public class Bhaskara  {
    public static void main(String[] args) {
        //Scanner p entrada do usuário
        Scanner ler = new Scanner(System.in);

        // Declaração das variáveis
        double a, b, c, delta, raiz1, raiz2;

        // Solicita os valores dos coeficientes ao usuário
        System.out.println("Insira o valor de A: ");
        a = ler.nextDouble();
        System.out.println("Insira o valor de B: ");
        b = ler.nextDouble();
        System.out.println("Insira o valor de C: ");
        c = ler.nextDouble();

        // Fecha Scanner
        ler.close();

        // Calcula o discriminante (delta)
        delta = Math.pow(b, 2) - (4 * a * c);

        // Determina as raízes com base no valor de delta
        if (delta > 0) {
            // Duas raízes reais distintas
            raiz1 = (-b + Math.sqrt(delta)) / (2 * a);
            raiz2 = (-b - Math.sqrt(delta)) / (2 * a);

            // Saída formatada utilizando printf
            // %.2f: Formata o número com 2 casas decimais
            // \n: Insere uma nova linha após a saída
            System.out.printf("Raiz 1: %.2f\n", raiz1);
            System.out.printf("Raiz 2: %.2f\n", raiz2);
        } else if (delta == 0) {
            // Uma raiz real (dupla)
            raiz1 = -b / (2 * a);

            // Saída formatada para uma única raiz
            System.out.printf("Raiz: %.2f\n", raiz1);
        } else {
            // Sem raízes reais
            System.out.println("Não tem raízes reais.");
        }
    }
}
