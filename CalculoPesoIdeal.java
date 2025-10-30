package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa calcula o peso ideal com base na altura e no sexo do usuário.
 */
public class CalculoPesoIdeal {
    public static void main(String[] args) {
        // Scanner para capturar a entrada do usuário
        Scanner ler = new Scanner(System.in);

        // Declaração de variáveis
        char sexo;
        double altura, peso;

        // Solicita a altura do usuário
        System.out.println("Digite sua altura:");
        altura = ler.nextDouble();

        // Solicita o sexo do usuário ('F' para feminino e 'M' para masculino)
        System.out.println("Qual seu sexo (use 'F' ou 'M'):");
        sexo = ler.next().charAt(0);

        // Calcula o peso ideal baseado no sexo
        if (sexo == 'F' || sexo == 'f') {
            peso = (62.1 * altura) - 44.7; // Fórmula para mulheres
        } else {
            peso = (72.7 * altura) - 58; // Fórmula para homens
        }

        // Exibe o peso ideal formatado com 3 casas decimais
        System.out.printf("Peso Ideal: %.3f kg\n", peso);

        // Fecha Scanner
        ler.close();
    }
}
