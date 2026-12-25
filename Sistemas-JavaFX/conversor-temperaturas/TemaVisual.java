import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.border.LineBorder;

public final class TemaVisual {

    public static final Color COR_FUNDO = Color.decode("#F4F6F9");
    public static final Color COR_TEXTO_PRINCIPAL = Color.decode("#1E293B");
    public static final Color COR_TEXTO_SECUNDARIO = Color.decode("#475569");
    public static final Color COR_RESULTADO_DESTAQUE = Color.decode("#8B0000");

    public static final Color COR_BOTAO_CONVERTER = Color.decode("#0F766E");
    public static final Color COR_BOTAO_LIMPAR = Color.decode("#EAB308");
    public static final Color COR_BOTAO_VOLTAR = Color.decode("#DC2626");

    public static final Font FONTE_RESULTADO_INICIAL = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONTE_RESULTADO_EXIBIDO = new Font("Segoe UI", Font.PLAIN, 17);

    private TemaVisual() {
    }

    public static JButton criarBotaoEscala(EscalaTemperatura escala) {
        JButton botao = new JButton(
            "<html><b>" + escala.getNome() + " (" + escala.getSimbolo() + ")</b></html>"
        );
        botao.setFont(new Font("Arial", Font.BOLD, 15));
        botao.setForeground(escala.getCor());
        botao.setBackground(Color.WHITE);
        botao.setBorder(new LineBorder(escala.getCor(), 2, true));
        configurarBotaoComum(botao);
        return botao;
    }

    public static JButton criarBotaoAcao(
        String texto,
        Color corFundo,
        Color corTexto,
        boolean destaque
    ) {
        JButton botao = new JButton("<html><b>" + texto + "</b></html>");
        botao.setFont(new Font("Arial", destaque ? Font.BOLD : Font.PLAIN, 15));
        botao.setBackground(corFundo);
        botao.setForeground(corTexto);
        configurarBotaoComum(botao);
        return botao;
    }

    private static void configurarBotaoComum(JButton botao) {
        botao.setOpaque(true);
        botao.setContentAreaFilled(true);
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static String toHex(Color cor) {
        return String.format("#%02X%02X%02X", cor.getRed(), cor.getGreen(), cor.getBlue());
    }
}