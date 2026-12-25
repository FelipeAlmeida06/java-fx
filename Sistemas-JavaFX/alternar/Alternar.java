// Executar:
// 1. javac Alternar.java        
// 2. java Alternar

import javax.swing.*;
import java.awt.*;

public class Alternar {

    public static void main(String[] args) {
        JFrame janela = new JFrame("Sistema alternar entre telas");

        janela.setSize(400, 300);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);

        // Gerenciador de telas
        CardLayout cardLayout = new CardLayout();

        // Painel princial
        JPanel painelPrincipal = new JPanel(cardLayout);

        // TELA 1
        JPanel tela1 = new JPanel();
        tela1.setLayout(new BorderLayout());

        JLabel lblTela1 = new JLabel("Tela 1", SwingConstants.CENTER);
        JButton btnIrParaTela2 = new JButton("Ir para a Tela 2");

        JLabel titulo1 = new JLabel("Bem-vindo ao Sistema - Tela 1",
                SwingConstants.CENTER);
        titulo1.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel texto1 = new JLabel(
                "<html><center>Esta e a primeira tela.<br>"
                + "Clique no botao abaixo para continuar.</center></html>",
                SwingConstants.CENTER);

        JPanel conteudo1 = new JPanel(new GridLayout(2, 1));
        conteudo1.add(titulo1);
        conteudo1.add(texto1);

        btnIrParaTela2.addActionListener(e -> {
            cardLayout.show(painelPrincipal, "tela2");
        });

        tela1.add(lblTela1, BorderLayout.CENTER);
        tela1.add(btnIrParaTela2, BorderLayout.SOUTH);

        // TELA 2
        JPanel tela2 = new JPanel();
        tela2.setLayout(new BorderLayout());

        JLabel lblTela2 = new JLabel("Tela 2", SwingConstants.CENTER);
        JButton btnVoltarParaTela1 = new JButton("Voltar para a Tela 1");

        JLabel titulo2 = new JLabel("Bem-vindo ao Sistema - Tela 2",
                SwingConstants.CENTER);
        titulo2.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel texto2 = new JLabel(
                "<html><center>Esta e a segunda tela.<br>"
                + "Clique no botao abaixo para voltar.</center></html>",
                SwingConstants.CENTER);

        JPanel conteudo2 = new JPanel(new GridLayout(2, 1));
        conteudo2.add(titulo2);
        conteudo2.add(texto2);

        btnVoltarParaTela1.addActionListener(e -> {
            cardLayout.show(painelPrincipal, "tela1");
        });

        tela2.add(lblTela2, BorderLayout.CENTER);
        tela2.add(btnVoltarParaTela1, BorderLayout.SOUTH);

        // ADICIONAR AS TELAS
        painelPrincipal.add(tela1, "tela1");
        tela1.add(conteudo1, BorderLayout.CENTER);
        painelPrincipal.add(tela2, "tela2");
        tela2.add(conteudo2, BorderLayout.CENTER);

        // Iniciar na tela 1
        cardLayout.show(painelPrincipal, "tela1");

        // Adicionar o painel principal na janela
        janela.add(painelPrincipal);

        // Exibir janela
        janela.setVisible(true);
    }
}