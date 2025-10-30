package etapa1;

import java.util.Scanner;
/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Realiza um questionário (V/F) e avalia se o candidato está apto para uma vaga de emprego com base nas respostas.
 */
public class VerificadorAptidaoVaga {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        String q1, q2, q3, q4, q5, q6, q7, q8, q9;

        // Coletando as respostas do usuário
        System.out.println("Você tem curso técnico de programação? (V/F)");
        q1 = ler.nextLine();
        System.out.println("Você tem curso superior de programming? (V/F)");
        q2 = ler.nextLine();
        System.out.println("Você tem menos de 3 anos de experiência em programação? (V/F)");
        q3 = ler.nextLine();
        System.out.println("Você se considera uma pessoa criativa? (V/F)");
        q4 = ler.nextLine();
        System.out.println("Você prefere liderar a ser liderado? (V/F)");
        q5 = ler.nextLine();
        System.out.println("Você prefere trabalhar sozinho a trabalhar em equipe? (V/F)");
        q6 = ler.nextLine();
        System.out.println("Você é autodidata (aprende sozinho)? (V/F)");
        q7 = ler.nextLine();
        System.out.println("Você aceitaria uma remuneração inicial de R$1500? (V/F)");
        q8 = ler.nextLine();
        System.out.println("Você só aceitaria trabalhar em escritórios da empresa dentro da grande BH? (V/F)");
        q9 = ler.nextLine();

        // Verificação das condições para decidir se a pessoa está apta ou não

        // Se a pessoa só quer trabalhar na grande BH, não está apta
        if (q9.equalsIgnoreCase("V")) {
            System.out.println("Você não está apto para a vaga.");

            // Se a pessoa prefere trabalhar sozinha ao invés de em equipe, não está apta
        } else if (q6.equalsIgnoreCase("V")) {
            System.out.println("Você não está apto para a vaga.");

            // Se a pessoa prefere liderar, mas aceita um salário inicial de R$1500, não está apta
        } else if (q8.equalsIgnoreCase("V") && q5.equalsIgnoreCase("V")) {
            System.out.println("Você não está apto para a vaga.");

            // Se a pessoa tem apenas curso técnico e menos de 3 anos de experiência, não está apta
        } else if (q1.equalsIgnoreCase("V") && q2.equalsIgnoreCase("F") && q3.equalsIgnoreCase("F")) {
            System.out.println("Você não está apto para a vaga.");

            // Se passou por todas as condições anteriores, está apta para a vaga
        } else {
            System.out.println("Você está apto para a vaga!");
        }

        ler.close(); // Fecha o Scanner para evitar consumo de recursos desnecessário
    }
}