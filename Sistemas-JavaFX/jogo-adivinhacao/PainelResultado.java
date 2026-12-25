// Classe responsável por apresentar mensagens, resultado final e botão para reiniciar.

import javax.swing.*;
import java.awt.*;

public class PainelResultado extends JPanel {
    private JLabel mensagem;
    private JLabel resultado;
    private JButton botaoJogarNovamente;

    public PainelResultado() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);
    
        mensagem = new JLabel("");
        mensagem.setFont(Estilo.TEXTO_PADRAO);
        mensagem.setForeground(Estilo.TEXTO);
        mensagem.setAlignmentX(Component.CENTER_ALIGNMENT);
    
        resultado = new JLabel("");
        resultado.setFont(Estilo.TITULO);
        resultado.setForeground(Estilo.ROXO);
        resultado.setAlignmentX(Component.CENTER_ALIGNMENT);
    
        botaoJogarNovamente = Estilo.criarBotao(
            "JOGAR NOVAMENTE",
            Estilo.VERDE
        );
        botaoJogarNovamente.setAlignmentX(Component.CENTER_ALIGNMENT);
        botaoJogarNovamente.setVisible(false);
    
        add(Box.createVerticalStrut(10));
        add(mensagem);
        add(Box.createVerticalStrut(8));
        add(resultado);
        add(Box.createVerticalStrut(14));
        add(botaoJogarNovamente);
    
        setVisible(false);
    }
    
    public void mostrarMensagem(String texto) {
        mensagem.setText(texto);
        setVisible(true);
        atualizarJanela();
    }
    
    public void mostrarResultado(String texto) {
        resultado.setText(texto);
        setVisible(true);
        atualizarJanela();
    }
    
    public void mostrarBotaoJogarNovamente() {
        botaoJogarNovamente.setVisible(true);
        setVisible(true);
        atualizarJanela();
    }
    
    public void limpar() {
        mensagem.setText("");
        resultado.setText("");
        botaoJogarNovamente.setVisible(false);
        setVisible(false);
    }
    
    private void atualizarJanela() {
        Window janela = SwingUtilities.getWindowAncestor(this);
        if (janela != null) {
            janela.pack();
        }
    }

    public JButton getBotaoJogarNovamente() {
        return botaoJogarNovamente;
    }

    public void limparMensagem() {
        mensagem.setText("");
    }
}