import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public final class TemaUI {
    public static final Color COR_FUNDO = Color.decode("#F4F6F9");
    public static final Color COR_CARD = Color.WHITE;
    public static final Color COR_TEXTO = Color.decode("#1E293B");
    public static final Color COR_SECUNDARIA = Color.decode("#475569");
    public static final Color COR_DESTAQUE = Color.decode("#0F766E");
    public static final Color COR_INFO = Color.decode("#2563EB");
    public static final Color COR_ALERTA = Color.decode("#EAB308");
    public static final Color COR_ERRO = Color.decode("#DC2626");
    public static final Color COR_BORDA = Color.decode("#CBD5E1");

    private TemaUI() {}

    public static JLabel criarRotulo(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setForeground(COR_SECUNDARIA);
        return label;
    }

    public static JTextField criarCampo() {
        JTextField campo = new JTextField(14);
        campo.setPreferredSize(new Dimension(260, 34));
        campo.setFont(new Font("Arial", Font.PLAIN, 16));
        campo.setHorizontalAlignment(JTextField.CENTER);
        campo.setBackground(Color.WHITE);
        campo.setBorder(new LineBorder(COR_BORDA, 1, true));
        return campo;
    }

    public static JButton criarBotao(String texto, Color fundo, Color frente) {
        JButton botao = new JButton("<html><b>" + texto + "</b></html>");
        botao.setFont(new Font("Arial", Font.BOLD, 14));
        botao.setForeground(frente);
        botao.setBackground(fundo);
        botao.setOpaque(true);
        botao.setContentAreaFilled(true);
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }

    public static String toHex(Color cor) {
        return String.format(
            "#%02X%02X%02X", cor.getRed(), cor.getGreen(), cor.getBlue()
        );
    }
}