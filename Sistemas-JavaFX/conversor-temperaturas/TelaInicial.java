import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.function.Consumer;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class TelaInicial extends JPanel {

    public TelaInicial(Consumer<EscalaTemperatura> aoSelecionarEscala) {
        setLayout(new BorderLayout(10, 20));
        setBackground(TemaVisual.COR_FUNDO);
        setBorder(new EmptyBorder(20, 24, 20, 24));

        JLabel titulo = new JLabel("Conversor de Temperaturas", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(TemaVisual.COR_TEXTO_PRINCIPAL);

        JLabel subtitulo = new JLabel(
            "Selecione a escala de temperaturas para iniciar a conversão:",
            SwingConstants.CENTER
        );
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitulo.setForeground(TemaVisual.COR_TEXTO_SECUNDARIO);

        JPanel painelBotoes = new JPanel(new GridLayout(1, 3, 12, 12));
        painelBotoes.setBackground(TemaVisual.COR_FUNDO);
        painelBotoes.setPreferredSize(new Dimension(0, 62));

        for (EscalaTemperatura escala : EscalaTemperatura.values()) {
            JButton botao = TemaVisual.criarBotaoEscala(escala);
            botao.addActionListener(e -> aoSelecionarEscala.accept(escala));
            painelBotoes.add(botao);
        }

        add(titulo, BorderLayout.NORTH);
        add(subtitulo, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);
    }
}