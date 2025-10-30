package etapa1;

import java.util.Scanner;
/**
 * Autor: Carlos Lucas Amaral Guimarães
 * Função: Calcula a nota final de um aluno com base na média das duas maiores notas de prova, nota do trabalho, faltas e idade, aplicando pesos específicos, e exibe o conceito final.
 */
public class SistemaAvaliacaoAluno {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double trabalho, notaFn, prova1, prova2, prova3,medProv,totalProv;
        int pesoFalta, pesoIdade, faltas, idade;

        System.out.println("Quantidade de faltas:");
        faltas = ler.nextInt();
        System.out.println("Nota Prova 1: ");
        prova1 = ler.nextDouble();
        System.out.println("Nota Prova 2: ");
        prova2 = ler.nextDouble();
        System.out.println("Nota Prova 3: ");
        prova3 = ler.nextDouble();
        System.out.println("Nota Trabalho : ");
        trabalho = ler.nextDouble();
        System.out.println("Digite a idade: ");
        idade = ler.nextInt();

        //Faltas
        if (faltas <= 5) {
            pesoFalta = 3;
        } else if (faltas <= 10) {
            pesoFalta = 2;
        } else {
            pesoFalta = 1;
        }

        //Idade
        if (idade <= 17) {
            pesoIdade = 1;
        } else if (idade > 18 && idade <= 50) {
            pesoIdade = 2;
        } else {
            pesoIdade = 3;
        }

        //Calculo Notas
        if (prova1 > prova3 && prova2 > prova3) {
            medProv = prova1 + prova2 /2;
        } else if (prova2 > prova1 && prova3 > prova1) {
            medProv = prova3 + prova2/2;
        } else {
            medProv = prova1 + prova3/2;
        }

        notaFn = (medProv * pesoFalta) + (trabalho * pesoIdade) ;

        System.out.println("Resultado: "+notaFn);

        // Reprovado ou não

        if (notaFn <= 50) {
            System.out.println("Resultado final: Reprovado");
        } else if (notaFn > 50 && notaFn <= 70) {
            System.out.println("Resultado final: Regular ");
        } else if (notaFn > 70 && notaFn <= 80 ) {
            System.out.println("Resultado final : Bom"); }
        else if (notaFn > 80 && notaFn <= 90) {
            System.out.println("Resultado final : Muito Bom");
        }else  {
            System.out.println("Resultado final : Exelente");
        }


    }


}