/*
 * Nome: Carlos Lucas Amaral Guimarães
 * Função: Solicita o nome, ano de nascimento e ano atual, e calcula a idade do usuário.
 */
package etapa1;

import java.util.Scanner;


public class CalculadoraIdade {
    // Carlos Lucas Amaral Guimarães
    // Função: Calcular a idade com base no ano de nascimento e ano atual fornecidos pelo usuário

    public static void main(String[] args) {
        String nome; // Variável para armazenar o nome do usuário
        int anoNasc, anoAtual, idade; // Variáveis para armazenar o ano de nascimento, ano atual e idade
        Scanner teclado = new Scanner(System.in); // Scanner para entrada de dados

        System.out.print("Digite seu nome: "); // Solicita o nome do usuário
        nome = teclado.nextLine(); // Lê o nome digitado pelo usuário

        System.out.print("Digite o ano em que você nasceu: "); // Solicita o ano de nascimento
        anoNasc = teclado.nextInt(); // Lê o ano de nascimento

        System.out.print("Digite o ano em que estamos: "); // Solicita o ano atual
        anoAtual = teclado.nextInt(); // Lê o ano atual

        idade = anoAtual - anoNasc; // Calcula a idade

        System.out.println(nome + ", você tem/terá " + idade + " anos em " + anoAtual); // Exibe a idade calculada
        teclado.close(); // Fecha o Scanner
    }
}