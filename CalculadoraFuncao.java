/*
 * Nome: Carlos Lucas Amaral Guimarães
 * Função: Solicita um valor 'X' (via caixa de diálogo) e calcula o resultado de uma expressão matemática.
 */
package etapa1;

import javax.swing.JOptionPane;


public class CalculadoraFuncao {
    public static void main(String[] args) {
        String XStr; // Variável para armazenar a entrada do usuário como string
        double X, resultado; // Variáveis para armazenar o valor de X e o resultado do cálculo

        // Coletando o valor de X do usuário via caixa de diálogo
        XStr = JOptionPane.showInputDialog(null,
                "Qual o valor de X? ",
                "Calculadora de função",
                JOptionPane.QUESTION_MESSAGE);

        // Convertendo a entrada de string para double
        X = Double.valueOf(XStr);

        // Processamento de dados
        // Corrigindo a expressão: ajustando a precedência dos operadores
        resultado = ((5 * X - 3) / Math.pow((X - 1), 1.0 / 7.0)) + (6 * X) - (1.0 / 7.0);

        // Exibindo o resultado em uma caixa de diálogo
        JOptionPane.showMessageDialog(null,
                "O resultado é: " + resultado,
                "Calculadora de função",
                JOptionPane.INFORMATION_MESSAGE);
    }
}