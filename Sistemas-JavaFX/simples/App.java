// Executar:
// 1. javac App.java        
// 2. java App

import javax.swing.*;                    // Todas as classes da biblioteca Swing são importadas
import java.awt.event.ActionListener;    // Interface responsável por escutar eventos de ação
import java.awt.event.ActionEvent;       // Representa o evento que aconteceu

public class App {
    public static void main(String[] args) {
        JFrame janela = new JFrame("Meu primeiro sistema");         // Janela

        JLabel lblCampoUsuario = new JLabel("Usuario:");            // Label
        lblCampoUsuario.setBounds(50, 50, 100, 30); // Define o tamanho do label  -->  X, Y, largura, altura

        JTextField campoLoginUsuario = new JTextField();            // Texto
        campoLoginUsuario.setBounds(50, 80, 150, 30);

        JPasswordField campoSenhaUsuario = new JPasswordField();   // Senha
        campoSenhaUsuario.setBounds(50, 180, 150, 30);

        JLabel lblSenhaUsuario = new JLabel("Senha:");              // Label
        lblSenhaUsuario.setBounds(50, 150, 150, 30);

        JButton botao = new JButton("Login");                       // Botao
        botao.setBounds(50, 230, 100, 30);      // Define o tamanho da botão  -->  X, Y, largura, altura

        // Adicionar uma ação ao clicar no botão
        botao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String usuario = campoLoginUsuario.getText();
                String senha = new String(campoSenhaUsuario.getPassword());
                System.out.printf("Usuario: %s\nSenha: %s\n", usuario, senha);
                
                // Limpar os campos no final
                campoLoginUsuario.setText("");
                campoSenhaUsuario.setText("");
            }
        });

        // Adicionar os itens na tela
        janela.add(botao);
        janela.add(lblCampoUsuario);
        janela.add(campoLoginUsuario);
        janela.add(lblSenhaUsuario);
        janela.add(campoSenhaUsuario);

        janela.setLayout(null);   // Define como os componentes serão organizados dentro da janela
        // O programador deverá definir a posição e o tamanho de cada componente usando setBounds().
        janela.setBounds(0, 0, 400, 600);    // Define o tamanho da janela  -->  X, Y, largura, altura
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);    // Define que ao fechar a janela, o programa será encerrado.
        janela.setVisible(true);   // Janela está visível
    }
}