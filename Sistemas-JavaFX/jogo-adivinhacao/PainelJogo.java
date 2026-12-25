// Classe responsável pelo campo de entrada, botões, barra de progresso e histórico.

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.List;

public class PainelJogo extends JPanel {
    private JTextField campoNumero;
    private JButton botaoVerificar;
    private JButton botaoTentarNovamente;
    private JProgressBar barraTentativas;

    private JLabel labelTentativas;
    private JLabel labelHistorico;

    private JPanel painelEntrada;

    public PainelJogo() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);

        // Campo de entrada
        campoNumero = new JTextField(10);

        campoNumero.setFont(Estilo.TITULO);
        campoNumero.setForeground(Estilo.TEXTO);
        campoNumero.setBackground(Estilo.FUNDO);
        campoNumero.setCaretColor(Estilo.TEXTO);
        campoNumero.setHorizontalAlignment(JTextField.CENTER);

        campoNumero.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(Estilo.ROXO, 2, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
            )
        );

        campoNumero.setMaximumSize(
            new Dimension(200, 40)
        );

        campoNumero.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Botão verificar
        botaoVerificar = Estilo.criarBotao(
            "VERIFICAR",
            Estilo.AZUL
        );

        // Botão tentar novamente
        botaoTentarNovamente = Estilo.criarBotao(
            "TENTAR NOVAMENTE",
            Estilo.ROXO
        );

        // Painel de entrada
        painelEntrada = new JPanel();

        painelEntrada.setLayout(
            new BoxLayout(painelEntrada, BoxLayout.Y_AXIS)
        );

        painelEntrada.setOpaque(false);

        painelEntrada.add(campoNumero);
        painelEntrada.add(Box.createVerticalStrut(15));
        painelEntrada.add(botaoVerificar);

        // Barra de tentativas
        barraTentativas = new JProgressBar(0, 3);

        barraTentativas.setStringPainted(true);
        barraTentativas.setValue(0);

        barraTentativas.setForeground(Estilo.ROXO);
        barraTentativas.setBackground(Estilo.FUNDO);

        barraTentativas.setString("0 de 3 tentativas utilizadas");

        barraTentativas.setBorder(
            BorderFactory.createEmptyBorder()
        );

        barraTentativas.setMaximumSize(
            new Dimension(350, 25)
        );

        barraTentativas.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Contador de tentativas
        labelTentativas = new JLabel(
            "Tentativas restantes: 3"
        );

        labelTentativas.setFont(Estilo.SUBTITULO);
        labelTentativas.setForeground(Estilo.TEXTO_SECUNDARIO);
        labelTentativas.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Histórico
        labelHistorico = new JLabel("Histórico: []");

        labelHistorico.setFont(Estilo.SUBTITULO);
        labelHistorico.setForeground(Estilo.TEXTO);
        labelHistorico.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Organização dos componentes
        add(painelEntrada);
        add(Box.createVerticalStrut(18));

        add(barraTentativas);
        add(Box.createVerticalStrut(8));

        add(labelTentativas);
        add(Box.createVerticalStrut(10));

        add(labelHistorico);
        add(Box.createVerticalStrut(8));

        add(botaoTentarNovamente);

        botaoTentarNovamente.setVisible(false);
    }

    public void atualizarTentativas(int tentativas) {
        barraTentativas.setValue(tentativas);

        barraTentativas.setString(
            tentativas + " de 3 tentativas utilizadas"
        );

        labelTentativas.setText(
            "Tentativas restantes: " + (3 - tentativas)
        );

        if (tentativas >= 3) {
            barraTentativas.setForeground(Estilo.VERMELHO);
        } else {
            barraTentativas.setForeground(Estilo.ROXO);
        }
    }

    public void atualizarHistorico(List<Integer> historico) {
        labelHistorico.setText("Histórico: " + historico);
    }

    public void mostrarCampo() {
        painelEntrada.setVisible(true);
        botaoTentarNovamente.setVisible(false);
        campoNumero.requestFocusInWindow();

        revalidate();
        repaint();
    }

    public void ocultarCampo() {
        painelEntrada.setVisible(false);
        botaoTentarNovamente.setVisible(false);

        revalidate();
        repaint();
    }

    public void mostrarBotaoTentarNovamente() {
        painelEntrada.setVisible(false);
        botaoTentarNovamente.setVisible(true);

        revalidate();
        repaint();
    }

    public void limpar() {
        campoNumero.setText("");
        labelHistorico.setText("Histórico: []");
        atualizarTentativas(0);
    }

    public void limparCampo() {
        campoNumero.setText("");
    }

    public JTextField getCampoNumero() {
        return campoNumero;
    }

    public JButton getBotaoVerificar() {
        return botaoVerificar;
    }

    public JButton getBotaoTentarNovamente() {
        return botaoTentarNovamente;
    }
}