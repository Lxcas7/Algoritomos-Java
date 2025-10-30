package etapa1;

import java.util.Scanner;

/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Este programa calcula o custo total de produção de bolas para a Copa do Mundo.
 */
public class CustoTotalProduçao {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        // Declaração de variáveis
        int totalGalpao, qBolas, qProd, defeito, meses, qGalpao, qCaixasCheia, qCaixaResto, bolasSobr, totalCaixas;
        double caixaP, aluguel, custoCX, custoGalp, custoTotal;

        // Entrada de dados
        System.out.println("Digite o total de bolas produzidas: ");
        qProd = ler.nextInt();
        System.out.println("Digite a quantidade de bolas com defeito: ");
        defeito = ler.nextInt();
        System.out.println("Digite o preço unitário da Caixa de Papelão: ");
        caixaP = ler.nextDouble();
        System.out.println("Meses até a Copa: ");
        meses = ler.nextInt();
        System.out.println("Valor do Aluguel: ");
        aluguel = ler.nextDouble();

        // Cálculo das bolas sem defeito
        qBolas = qProd - defeito;

        // Cálculo das caixas necessárias
        qCaixasCheia = qBolas / 10;
        bolasSobr = qBolas % 10;

        if (bolasSobr > 0) {
            totalCaixas = qCaixasCheia + 1;
        } else {
            totalCaixas = qCaixasCheia;
        }

        // Cálculo dos galpões necessários
        qGalpao = totalCaixas / 850;
        qCaixaResto = totalCaixas % 850;

        if (qCaixaResto > 0) {
            totalGalpao = qGalpao + 1;
        } else {
            totalGalpao = qGalpao;
        }

        // Cálculo dos custos
        custoCX = totalCaixas * caixaP;
        custoGalp = (totalGalpao * aluguel) * meses;
        custoTotal = custoCX + custoGalp;

        // Exibição do resultado
        System.out.printf("Custo Total: R$ %.2f", custoTotal);

        // Fecha o Scanner
        ler.close();
    }
}
