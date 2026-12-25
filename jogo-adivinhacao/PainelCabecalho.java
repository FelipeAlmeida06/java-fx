// Classe responsável pelo título e pela mensagem inicial.

import javax.swing.*;
import java.awt.*;

public class PainelCabecalho extends JPanel {
    private JLabel titulo;
    private JLabel mensagem;

    public PainelCabecalho() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);

        titulo = new JLabel("JOGO DE ADIVINHAÇÃO");
        titulo.setFont(Estilo.TITULO);
        titulo.setForeground(Estilo.ROXO);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        mensagem = new JLabel(
            "Adivinhe o número entre 0 e 20!"
        );

        mensagem.setFont(Estilo.SUBTITULO);
        mensagem.setForeground(Estilo.TEXTO_SECUNDARIO);
        mensagem.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(titulo);
        add(Box.createVerticalStrut(12));
        add(mensagem);
        add(Box.createVerticalStrut(18));
    }

    public void atualizarMensagem(String texto) {
        mensagem.setText(texto);
    }
}