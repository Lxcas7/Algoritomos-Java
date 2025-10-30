/*
 * Nome: Carlos Lucas Amaral Guimarães
 * Função: Solicita os 9 primeiros dígitos de um CPF (via JOptionPane) e calcula os 2 dígitos verificadores.
 */
package etapa1;

import javax.swing.JOptionPane;

public class ValidadorDigitoCPF {
    public static void main(String[] args) {
        String cpfStr; // Variável para armazenar a entrada do usuário como string (9 primeiros dígitos do CPF)
        int d1, d2; // Variáveis para armazenar os dígitos verificadores

        // Coletando os 9 primeiros dígitos do CPF do usuário via caixa de diálogo
        cpfStr = JOptionPane.showInputDialog(null,
                "Digite os 9 primeiros dígitos do CPF:",
                "Calculadora de CPF",
                JOptionPane.QUESTION_MESSAGE);

        // Convertendo os caracteres da string para inteiros individuais sem substring
        int numeroCpf = Integer.valueOf(cpfStr);
        int n1 = numeroCpf / 100000000;
        int n2 = (numeroCpf / 10000000) % 10;
        int n3 = (numeroCpf / 1000000) % 10;
        int n4 = (numeroCpf / 100000) % 10;
        int n5 = (numeroCpf / 10000) % 10;
        int n6 = (numeroCpf / 1000) % 10;
        int n7 = (numeroCpf / 100) % 10;
        int n8 = (numeroCpf / 10) % 10;
        int n9 = numeroCpf % 10;

        // Cálculo do primeiro dígito verificador (DV1)
        int soma1 = (n1 * 10) + (n2 * 9) + (n3 * 8) + (n4 * 7) + (n5 * 6) + (n6 * 5) + (n7 * 4) + (n8 * 3) + (n9 * 2);
        int resto1 = soma1 % 11;
        // Cada número do CPF é multiplicado por um peso, que começa em 10 e vai diminuindo até 2.

        if (resto1 < 2) {
            d1 = 0;
        } else {
            d1 = 11 - resto1;
        }

        // Cálculo do segundo dígito verificador (DV2)
        int soma2 = (n1 * 11) + (n2 * 10) + (n3 * 9) + (n4 * 8) + (n5 * 7) + (n6 * 6) + (n7 * 5) + (n8 * 4) + (n9 * 3) + (d1 * 2);
        int resto2 = soma2 % 11;

        if (resto2 < 2) {
            d2 = 0;
        } else {
            d2 = 11 - resto2;
        }

        // Exibindo o CPF completo com os dígitos verificadores
        String cpfCompleto = cpfStr + "-" + d1 + d2;
        JOptionPane.showMessageDialog(null,
                "CPF completo: " + cpfCompleto,
                "Calculadora de CPF",
                JOptionPane.INFORMATION_MESSAGE);
    }
}