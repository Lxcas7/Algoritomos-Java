package etapa1;

// Carlos Lucas Amaral Guimarães
// Imprime a quantidade de poluente e multa

import java.util.Scanner;

public class TabelaMultaPoluicao {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        long poluenteFaixa1, poluenteFaixa2; // Valores das faixas de poluentes emitidos
        double multaFaixa1, multaFaixa2, multaFaixa3; // Multas aplicadas conforme a faixa de poluição

        System.out.println("Digite a primeira faixa de poluente:");
        poluenteFaixa1 = teclado.nextLong(); // Lê o valor da primeira faixa de poluente

        System.out.println("Digite a multa da 1° faixa:");
        multaFaixa1 = teclado.nextDouble(); // Lê a multa correspondente à primeira faixa

        System.out.println("Digite a segunda faixa de poluente:");
        poluenteFaixa2 = teclado.nextLong(); // Lê o valor da segunda faixa de poluente

        System.out.println("Digite a multa até a 2° faixa:");
        multaFaixa2 = teclado.nextDouble(); // Lê a multa correspondente até a segunda faixa

        System.out.println("Digite a multa acima da 2° faixa:");
        multaFaixa3 = teclado.nextDouble(); // Lê a multa para emissões acima da segunda faixa

        teclado.close(); // Fecha o Scanner

        // Exibe a tabela formatada com os valores informados
        System.out.println(
                "==============================================================" +
                        "\n       Quantidade de Poluente Emitido x Valor da Multa" +
                        "\n--------------------------------------------------------------" +
                        "\nAté " + poluenteFaixa1 + " Multa de R$" + multaFaixa1 +
                        "\n--------------------------------------------------------------" +
                        "\nAcima de " + poluenteFaixa1 + " até " + poluenteFaixa2 + " multa de R$" + multaFaixa2 +
                        "\n--------------------------------------------------------------" +
                        "\nAcima de " + poluenteFaixa2 + " multa de R$" + multaFaixa3 + " por poluente emitido" +
                        "\n=============================================================="
        );
    }
}