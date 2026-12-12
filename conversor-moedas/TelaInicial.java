import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.function.Consumer;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class TelaInicial extends JPanel {

    public TelaInicial(Consumer<Moeda> aoSelecionarMoeda) {
        setLayout(new BorderLayout(10, 18));
        setBackground(TemaVisual.COR_FUNDO);
        setBorder(new EmptyBorder(22, 28, 24, 28));

        JLabel titulo = new JLabel("Conversor de Moedas", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setForeground(TemaVisual.COR_TEXTO_PRINCIPAL);

        JLabel subtitulo = new JLabel(
            "Selecione a moeda de origem para iniciar a conversão:",
            SwingConstants.CENTER
        );
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitulo.setForeground(TemaVisual.COR_TEXTO_SECUNDARIO);

        JPanel painelTopo = new JPanel(new GridLayout(2, 1, 5, 5));
        painelTopo.setBackground(TemaVisual.COR_FUNDO);
        painelTopo.add(titulo);
        painelTopo.add(subtitulo);

        JPanel painelBotoes = new JPanel(new GridLayout(3, 3, 12, 12));
        painelBotoes.setBackground(TemaVisual.COR_FUNDO);

        for (Moeda moeda : Moeda.values()) {
            JButton botao = TemaVisual.criarBotaoMoeda(moeda);
            botao.addActionListener(e -> aoSelecionarMoeda.accept(moeda));
            painelBotoes.add(botao);
        }

        add(painelTopo, BorderLayout.NORTH);
        add(painelBotoes, BorderLayout.CENTER);
    }
}