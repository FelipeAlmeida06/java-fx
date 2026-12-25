// Classe responsável por organizar os painéis na janela.

import javax.swing.*;
import java.awt.*;

public class PainelPrincipal extends JPanel {
    private JPanel painelCard;

    public PainelPrincipal() {
        setLayout(new GridBagLayout());
        setBackground(Estilo.FUNDO);

        painelCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(Estilo.CARD);
                g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(), 25, 25
                );

                g2.dispose();
            }
        };

        painelCard.setOpaque(false);
        painelCard.setLayout(
            new BoxLayout(painelCard, BoxLayout.Y_AXIS)
        );

        painelCard.setBorder(
            BorderFactory.createEmptyBorder(24, 24, 14, 24)
        );

        painelCard.setPreferredSize(null);
        painelCard.setMinimumSize(new Dimension(420, 0));
        painelCard.setMaximumSize(new Dimension(420, Integer.MAX_VALUE));

        add(painelCard);
    }

    public void adicionarPainel(JPanel painel) {
        painel.setAlignmentX(Component.CENTER_ALIGNMENT);
        painel.setOpaque(false);
        painelCard.add(painel);
    }
}