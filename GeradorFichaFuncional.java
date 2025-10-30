/*
 * Nome: Carlos Lucas Amaral Guimarães
 * Função: Coleta dados pessoais e profissionais do usuário e exibe uma ficha funcional formatada.
 */
package etapa1;

import java.util.Scanner;

public class GeradorFichaFuncional {
    public static void main(String[] args) {
        String nome, cpf, ci, empresa; // Variáveis para armazenar informações pessoais e profissionais
        long eleitor, cnh; // Variáveis para armazenar documentos numéricos
        double salario; // Variável para armazenar o salário

        Scanner teclado = new Scanner(System.in); // Scanner para entrada de dados

        System.out.println("Digite seu nome completo:"); // Solicita o nome completo
        nome = teclado.nextLine(); // Lê o nome completo

        System.out.println("Digite seu CPF:"); // Solicita o CPF
        cpf = teclado.nextLine(); // Lê o CPF

        System.out.println("Digite seu C.I:"); // Solicita o C.I
        ci = teclado.nextLine(); // Lê o C.I

        System.out.println("Digite seu Título de Eleitor:"); // Solicita o título de eleitor
        eleitor = teclado.nextLong(); // Lê o título de eleitor

        System.out.println("Digite sua CNH:"); // Solicita a CNH
        cnh = teclado.nextLong(); // Lê a CNH
        teclado.nextLine(); // Limpa o buffer do teclado

        System.out.println("Digite a empresa:"); // Solicita o nome da empresa
        empresa = teclado.nextLine(); // Lê o nome da empresa

        System.out.println("Digite o salário:"); // Solicita o salário
        salario = teclado.nextDouble(); // Lê o salário

        teclado.close(); // Fecha o Scanner

        // Exibe a ficha funcional formatada
        System.out.println(
                "FICHA FUNCIONAL DE: " + nome +
                        "\nDocumentos:\nCPF......................................" + cpf +
                        "\nC.I......................................" + ci +
                        "\nTítulo de eleitor........................" + eleitor +
                        "\nCarteira de motorista ..................." + cnh +
                        "\n\nEmpresa: " + empresa +
                        "\nSalário: R$" + salario
        );
    }
}