package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa calcula o índice de massa corporal (IMC) de uma pessoa
 * com base em sua altura e peso, determinando sua classificação corporal.
 */
public class IMC {
    public static void main(String[] args) {
        //  Scanner para a entrada do usuário
        Scanner ler = new Scanner(System.in);

        // Declaração das variáveis
        double peso, altura;
        int imc;

        // Solicita ao usuário a altura e o peso
        System.out.println("Digite sua altura (em metros): ");
        altura = ler.nextDouble();
        System.out.println("Digite seu peso (em quilogramas): ");
        peso = ler.nextDouble();

        // Fecha Scanner
        ler.close();

        // Calcula o IMC (convertido para inteiro apenas para facilitar a classificação)
        imc = (int) (peso / Math.pow(altura, 2));

        // Determina a classificação do IMC
        if (imc > 27) {
            System.out.println("Pessoa está obesa.");
        } else if (imc >= 25) {
            System.out.println("Pessoa está acima do peso.");
        } else if (imc >= 20) {
            System.out.println("Pessoa está no peso ideal.");
        } else if (imc >= 18) {
            System.out.println("Pessoa está abaixo do peso.");
        } else {
            System.out.println("Pessoa está desnutrida.");
        }

        // Imprime o valor do IMC calculado
        System.out.println("IMC calculado: " + imc);
    }
}