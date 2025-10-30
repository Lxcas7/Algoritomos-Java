/*
 * Nome: Carlos Lucas Amaral Guimarães
 * Função: Solicita um número ao usuário e calcula o seu fatorial.
 */
package etapa1;

import java.util.Scanner;


public class CalculadoraFatorial {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in); // para capturar entrada do usuário
        System.out.print("Informe o número: "); // Mensagem para entrada
        long numero = teclado.nextLong(); // Captura o número digitado pelo usuário
        long fatorial = 1L; // Inicializa o fatorial como 1, pois 0! = 1 e 1! = 1

        // Estrutura de repetição para calcular o fatorial
        for (long contador = 2; contador <= numero; contador++) {
            fatorial = fatorial * contador; // Multiplica o fatorial pelo contador
        }

        System.out.println("Fatorial= " + fatorial); // Exibe o resultado final
        teclado.close(); // Fecha objeto Scanner
    }
}