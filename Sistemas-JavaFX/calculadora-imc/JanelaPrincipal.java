import javax.swing.*;
import java.awt.*;

public class JanelaPrincipal extends JFrame {
    private static final String TELA_CALCULADORA = "CALCULADORA";
    private static final String TELA_EXPLICACAO = "EXPLICACAO";

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel containerTelas = new JPanel(cardLayout);

    public JanelaPrincipal() {
        super("Sistema - Calculadora de IMC");
        setSize(680, 560);
        setMinimumSize(new Dimension(560, 500));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        containerTelas.setBackground(TemaUI.COR_FUNDO);

        TelaCalculadora telaCalculadora = new TelaCalculadora(
            this, () -> mostrarTela(TELA_EXPLICACAO)
        );
        TelaExplicacao telaExplicacao = new TelaExplicacao(
            () -> mostrarTela(TELA_CALCULADORA)
        );

        containerTelas.add(telaCalculadora, TELA_CALCULADORA);
        containerTelas.add(telaExplicacao, TELA_EXPLICACAO);

        add(containerTelas);
        mostrarTela(TELA_CALCULADORA);
    }

    private void mostrarTela(String nomeTela) {
        cardLayout.show(containerTelas, nomeTela);
    }
}