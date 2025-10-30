package etapa1;

import java.util.Scanner;
import javax.swing.JOptionPane;

public class FichaFuncional {
    public static void main(String[] args) {
        // Declaração das variáveis para armazenar os dados da ficha funcional
        String nome, cpf, ci, titulo, cnh, empresa, salario;

        // Lê os dados do arquivo 'Ficha.txt' usando o Scanner
        Scanner ler = new Scanner(FichaFuncional.class.getResourceAsStream("Ficha.txt"));

        // Lê cada linha do arquivo e armazena nas variáveis correspondentes
        nome = ler.nextLine();
        cpf = ler.nextLine();
        ci = ler.nextLine();
        titulo = ler.nextLine();
        cnh = ler.nextLine();
        empresa = ler.nextLine();
        salario = ler.nextLine();

        // Fecha o scanner após a leitura do arquivo
        ler.close();

        // Exibe os dados da ficha funcional usando JOptionPane
        JOptionPane.showMessageDialog(null, "FICHA FUNCIONAL DE: " + nome +
                "\nDocumentos:\nCPF...................................................." + cpf +
                "\nC.I......................................................." + ci +
                "\nTitulo de eleitor..............................." + titulo +
                "\nCarteira de motorista ..................." + cnh +
                "\n\nEmpresa: " + empresa +
                "\nSalario: R$ " + salario, "Ficha", JOptionPane.INFORMATION_MESSAGE);
    }
}
