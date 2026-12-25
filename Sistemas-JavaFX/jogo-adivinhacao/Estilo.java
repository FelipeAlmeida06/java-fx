import javax.swing.*;
import java.awt.*;

public class Estilo {
    // Cores
    public static final Color FUNDO =
        new Color(15, 23, 42);

    public static final Color CARD =
        new Color(30, 41, 59);

    public static final Color AZUL =
        new Color(59, 130, 246);

    public static final Color ROXO =
        new Color(139, 92, 246);

    public static final Color VERDE =
        new Color(34, 197, 94);

    public static final Color VERMELHO =
        new Color(239, 68, 68);

    public static final Color TEXTO =
        new Color(241, 245, 249);

    public static final Color TEXTO_SECUNDARIO =
        new Color(148, 163, 184);

    // Fontes
    public static final Font TITULO =
        new Font("Arial", Font.BOLD, 23);

    public static final Font SUBTITULO =
        new Font("Arial", Font.PLAIN, 13);

    public static final Font TEXTO_PADRAO =
        new Font("Arial", Font.BOLD, 14);

    // Criação de botões
    public static JButton criarBotao(
        String texto,
        Color cor
    ) {

        JButton botao = new JButton(texto);

        botao.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        botao.setForeground(Color.WHITE);

        botao.setBackground(cor);

        botao.setFocusPainted(false);

        botao.setBorderPainted(false);

        botao.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        botao.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        botao.setMaximumSize(
            new Dimension(350, 45)
        );

        botao.setPreferredSize(
            new Dimension(350, 45)
        );
        return botao;
    }
}