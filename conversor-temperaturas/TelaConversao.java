import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class TelaConversao extends JPanel {

    private final Conversor service;
    private final JLabel lblTitulo;
    private final JLabel lblTemperatura;
    private final JTextField campoTemperatura;
    private final JLabel lblResultado;

    private EscalaTemperatura escalaAtual = EscalaTemperatura.CELSIUS;

    public TelaConversao(Conversor service, Runnable aoVoltar) {
        this.service = service;

        setLayout(new BorderLayout(10, 15));
        setBackground(TemaVisual.COR_FUNDO);
        setBorder(new EmptyBorder(20, 24, 20, 24));

        lblTitulo = new JLabel("Conversão de Temperatura", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setForeground(TemaVisual.COR_TEXTO_PRINCIPAL);

        lblTemperatura = new JLabel("Digite a temperatura:", SwingConstants.CENTER);
        lblTemperatura.setFont(new Font("Arial", Font.BOLD, 14));
        lblTemperatura.setForeground(TemaVisual.COR_TEXTO_SECUNDARIO);
        lblTemperatura.setAlignmentX(Component.CENTER_ALIGNMENT);

        campoTemperatura = new JTextField();
        campoTemperatura.setFont(new Font("Arial", Font.BOLD, 16));
        campoTemperatura.setForeground(TemaVisual.COR_TEXTO_PRINCIPAL);
        campoTemperatura.setBackground(Color.WHITE);
        campoTemperatura.setHorizontalAlignment(JTextField.CENTER);
        campoTemperatura.setPreferredSize(new Dimension(190, 38));
        campoTemperatura.setMaximumSize(new Dimension(190, 38));
        campoTemperatura.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblResultado = new JLabel("Os resultados aparecerão aqui", SwingConstants.CENTER);
        lblResultado.setFont(TemaVisual.FONTE_RESULTADO_INICIAL);
        lblResultado.setForeground(TemaVisual.COR_TEXTO_PRINCIPAL);
        lblResultado.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel painelCampos = new JPanel();
        painelCampos.setLayout(new BoxLayout(painelCampos, BoxLayout.Y_AXIS));
        painelCampos.setBackground(TemaVisual.COR_FUNDO);
        painelCampos.setBorder(new EmptyBorder(8, 12, 8, 12));

        painelCampos.add(Box.createVerticalStrut(10));
        painelCampos.add(lblTemperatura);
        painelCampos.add(Box.createVerticalStrut(10));
        painelCampos.add(campoTemperatura);
        painelCampos.add(Box.createVerticalStrut(22));
        painelCampos.add(lblResultado);

        JButton btnConverter = TemaVisual.criarBotaoAcao(
            "Converter", TemaVisual.COR_BOTAO_CONVERTER, Color.WHITE, true
        );
        JButton btnLimpar = TemaVisual.criarBotaoAcao(
            "Limpar", TemaVisual.COR_BOTAO_LIMPAR, TemaVisual.COR_TEXTO_PRINCIPAL, false
        );
        JButton btnVoltar = TemaVisual.criarBotaoAcao(
            "Voltar", TemaVisual.COR_BOTAO_VOLTAR, TemaVisual.COR_TEXTO_PRINCIPAL, false
        );

        JPanel painelInferior = new JPanel(new GridLayout(1, 3, 10, 10));
        painelInferior.setBackground(TemaVisual.COR_FUNDO);
        painelInferior.setPreferredSize(new Dimension(0, 46));
        painelInferior.add(btnConverter);
        painelInferior.add(btnLimpar);
        painelInferior.add(btnVoltar);

        btnConverter.addActionListener(e -> converterTemperatura());
        btnLimpar.addActionListener(e -> limparCampos("Resultado:"));
        btnVoltar.addActionListener(e -> {
            limparCampos("Resultado:");
            aoVoltar.run();
        });

        add(lblTitulo, BorderLayout.NORTH);
        add(painelCampos, BorderLayout.CENTER);
        add(painelInferior, BorderLayout.SOUTH);
    }

    public void prepararParaEscala(EscalaTemperatura escala) {
        this.escalaAtual = escala;
        lblTitulo.setText("Conversão de " + escala.getNome());
        lblTitulo.setForeground(escala.getCor());
        lblTemperatura.setText(
            "Digite a temperatura em " + escala.getNome() + " (" + escala.getSimbolo() + "):"
        );
        campoTemperatura.setText("");
        lblResultado.setFont(TemaVisual.FONTE_RESULTADO_INICIAL);
        lblResultado.setText("Resultado:");
        SwingUtilities.invokeLater(campoTemperatura::requestFocusInWindow);
    }

    private void converterTemperatura() {
        try {
            double valor = service.parseValor(campoTemperatura.getText());
            Conversor.ResultadoConversao resultado = service.converter(escalaAtual, valor);

            if (service.estaAbaixoDoZeroAbsoluto(resultado.celsius())) {
                JOptionPane.showMessageDialog(
                    this,
                    "Temperatura abaixo do zero absoluto!"
                );
                campoTemperatura.requestFocusInWindow();
                return;
            }

            String html = service.montarHtmlResultado(
                resultado,
                TemaVisual.toHex(TemaVisual.COR_RESULTADO_DESTAQUE)
            );
            lblResultado.setFont(TemaVisual.FONTE_RESULTADO_EXIBIDO);
            lblResultado.setText(html);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Digite uma temperatura válida!"
            );
            campoTemperatura.requestFocusInWindow();
        }
    }

    private void limparCampos(String textoResultado) {
        campoTemperatura.setText("");
        lblResultado.setText(textoResultado);
        campoTemperatura.requestFocusInWindow();
    }
}