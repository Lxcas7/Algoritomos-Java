package etapa1;

import javax.swing.JOptionPane;


public class ColetorFichaPessoalGUI {
    // Nome: Carlos Lucas Amaral Guimarães
    // Função: Coleta nome completo e imprime na tela através do JOptionPane

    public static void main(String[] args) {
        // Declaração de variáveis para armazenar o nome completo e a idade
        String nome1, nomeMeio, sobrenome, idade;

        // Exibe uma janela de entrada de dados (Input Dialog) para coletar o primeiro nome
        nome1 = JOptionPane.showInputDialog(null,
                "Qual seu primeiro nome:",  // Pergunta exibida na janela
                "Ficha",  // Título da janela
                JOptionPane.QUESTION_MESSAGE);  // Ícone de pergunta

        // Exibe uma janela de entrada para o nome do meio
        nomeMeio = JOptionPane.showInputDialog(null,
                "Qual seu nome do meio:",
                "Ficha",
                JOptionPane.QUESTION_MESSAGE);

        // Exibe uma janela de entrada para o sobrenome
        sobrenome = JOptionPane.showInputDialog(null,
                "Qual seu sobrenome:",
                "Ficha",
                JOptionPane.QUESTION_MESSAGE);

        // Exibe uma janela de entrada para a idade
        idade = JOptionPane.showInputDialog(null,
                "Qual sua idade:",
                "Ficha",
                JOptionPane.QUESTION_MESSAGE);

        // Exibe a mensagem final com os dados coletados em uma janela de mensagem (Message Dialog)
        JOptionPane.showMessageDialog(null,
                sobrenome + ", " + nome1 + " " + nomeMeio + "\nIdade: " + idade + " anos.",
                "Ficha",  // Título da janela
                JOptionPane.INFORMATION_MESSAGE);  // Ícone de informação
    }
}