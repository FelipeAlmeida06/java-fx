// Executar:
// 1. javac -encoding UTF-8 *.java
// 2. java ConversorMoedas

import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class ConversorMoedas {

    private static final String TELA_INICIO = "inicio";
    private static final String TELA_CONVERSAO = "conversao";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame janela = new JFrame("Sistema - Conversor de Moedas");
            janela.setSize(720, 570);
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            janela.setLocationRelativeTo(null);

            CardLayout cardLayout = new CardLayout();
            JPanel painelPrincipal = new JPanel(cardLayout);
            painelPrincipal.setBackground(TemaVisual.COR_FUNDO);

            ConversorMoeda service = new ConversorMoeda();

            TelaConversao telaConversao = new TelaConversao(
                service,
                () -> cardLayout.show(painelPrincipal, TELA_INICIO)
            );

            TelaInicial telaInicial = new TelaInicial(moeda -> {
                telaConversao.prepararParaMoeda(moeda);
                cardLayout.show(painelPrincipal, TELA_CONVERSAO);
            });

            painelPrincipal.add(telaInicial, TELA_INICIO);
            painelPrincipal.add(telaConversao, TELA_CONVERSAO);
            cardLayout.show(painelPrincipal, TELA_INICIO);

            janela.add(painelPrincipal);
            janela.setVisible(true);
        });
    }
}