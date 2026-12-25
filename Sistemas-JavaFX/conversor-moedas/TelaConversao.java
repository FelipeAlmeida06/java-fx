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
import java.util.Locale;

public class TelaConversao extends JPanel {

    private static final String TEXTO_INICIAL_RESULTADO = "Os resultados aparecerão aqui";

    private final ConversorMoeda service;
    private final JLabel lblTitulo;
    private final JLabel lblMoeda;
    private final JLabel lblSubinfoMoeda;
    private final JTextField campoValor;
    private final JLabel lblResultado;

    private Moeda moedaOrigem = Moeda.BRL;

    public TelaConversao(ConversorMoeda service, Runnable aoVoltar) {
        this.service = service;

        setLayout(new BorderLayout(10, 15));
        setBackground(TemaVisual.COR_FUNDO);
        setBorder(new EmptyBorder(20, 26, 20, 26));

        lblTitulo = new JLabel("Conversão de Moedas", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 23));
        lblTitulo.setForeground(TemaVisual.COR_TEXTO_PRINCIPAL);

        lblMoeda = new JLabel("Digite o valor:", SwingConstants.CENTER);
        lblMoeda.setFont(new Font("Arial", Font.BOLD, 15));
        lblMoeda.setForeground(TemaVisual.COR_TEXTO_SECUNDARIO);

        lblSubinfoMoeda = new JLabel("", SwingConstants.CENTER);
        lblSubinfoMoeda.setFont(new Font("Arial", Font.ITALIC, 12));
        lblSubinfoMoeda.setForeground(TemaVisual.COR_TEXTO_SECUNDARIO);

        campoValor = new JTextField();
        campoValor.setFont(new Font("Arial", Font.BOLD, 17));
        campoValor.setForeground(TemaVisual.COR_TEXTO_PRINCIPAL);
        campoValor.setBackground(Color.WHITE);
        campoValor.setHorizontalAlignment(JTextField.CENTER);
        campoValor.setPreferredSize(new Dimension(220, 40));
        campoValor.setMaximumSize(new Dimension(220, 40));

        lblResultado = new JLabel(TEXTO_INICIAL_RESULTADO, SwingConstants.CENTER);
        lblResultado.setFont(TemaVisual.FONTE_RESULTADO_INICIAL);
        lblResultado.setForeground(TemaVisual.COR_TEXTO_PRINCIPAL);

        JPanel painelCampos = new JPanel();
        painelCampos.setLayout(new BoxLayout(painelCampos, BoxLayout.Y_AXIS));
        painelCampos.setBackground(TemaVisual.COR_FUNDO);
        painelCampos.setBorder(new EmptyBorder(8, 12, 8, 12));

        lblMoeda.setAlignmentX(Component.CENTER_ALIGNMENT);
        campoValor.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblResultado.setAlignmentX(Component.CENTER_ALIGNMENT);

        painelCampos.add(Box.createVerticalStrut(12));
        painelCampos.add(lblMoeda);

        lblSubinfoMoeda.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelCampos.add(Box.createVerticalStrut(4));
        painelCampos.add(lblSubinfoMoeda);

        painelCampos.add(Box.createVerticalStrut(10));
        painelCampos.add(campoValor);
        painelCampos.add(Box.createVerticalStrut(22));
        painelCampos.add(lblResultado);

        JButton btnConverter = TemaVisual.criarBotaoAcao(
            "Converter", TemaVisual.COR_BOTAO_CONVERTER, Color.WHITE, true
        );
        JButton btnLimpar = TemaVisual.criarBotaoAcao(
            "Limpar", TemaVisual.COR_BOTAO_LIMPAR, TemaVisual.COR_TEXTO_PRINCIPAL, false
        );
        JButton btnVoltar = TemaVisual.criarBotaoAcao(
            "Voltar", TemaVisual.COR_BOTAO_VOLTAR, Color.WHITE, false
        );

        JPanel painelInferior = new JPanel(new GridLayout(1, 3, 10, 10));
        painelInferior.setBackground(TemaVisual.COR_FUNDO);
        painelInferior.setPreferredSize(new Dimension(0, 48));
        painelInferior.add(btnConverter);
        painelInferior.add(btnLimpar);
        painelInferior.add(btnVoltar);

        btnConverter.addActionListener(e -> converterValor());
        btnLimpar.addActionListener(e -> limparCampos());
        btnVoltar.addActionListener(e -> {
            limparCampos();
            aoVoltar.run();
        });

        add(lblTitulo, BorderLayout.NORTH);
        add(painelCampos, BorderLayout.CENTER);
        add(painelInferior, BorderLayout.SOUTH);
    }

    public void prepararParaMoeda(Moeda moeda) {
        this.moedaOrigem = moeda;
        lblTitulo.setText("Conversão de " + moeda.getNome());
        lblTitulo.setForeground(moeda.getCor());
        lblMoeda.setText(
            "Digite o valor em " + moeda.getNome() + " (" + moeda.getSigla() + "):"
        );
        lblSubinfoMoeda.setText(montarTextoSubinfo(moeda));
        limparCampos();
        SwingUtilities.invokeLater(campoValor::requestFocusInWindow);
    }


    private String montarTextoSubinfo(Moeda moeda) {
        Locale ptBr = Locale.forLanguageTag("pt-BR");
        if (moeda == Moeda.BRL) {
            return "Moeda base do sistema (1 BRL = R$ 1,00 — ref. 11/12/2026)";
        }
        if (moeda == Moeda.USD) {
            return String.format(
                ptBr,
                //"Cotação ref. 11/12/2026: 1 USD = R$ %.2f (exato: R$ 5,7454 | 1 BRL = US$ 0,1741)",
                "Cotação ref. 11/12/2026: 1 USD = R$ %.2f",
                moeda.getTaxaEmReais()
            );
        }
        return String.format(
            ptBr,
            "Cotação ref. 11/12/2026: 1 %s = R$ %.2f",
            moeda.getSigla(),
            moeda.getTaxaEmReais()
        );
    }

    private void converterValor() {
        try {
            double valor = service.parseValor(campoValor.getText());

            if (!service.ehValorValido(valor)) {
                JOptionPane.showMessageDialog(
                    this,
                    "Digite um valor numérico válido e não negativo!",
                    "Valor inválido",
                    JOptionPane.WARNING_MESSAGE
                );
                campoValor.requestFocusInWindow();
                return;
            }

            ConversorMoeda.ResultadoConversao resultado =
                service.converter(moedaOrigem, valor);

            String html = service.montarHtmlResultado(
                resultado,
                TemaVisual.toHex(TemaVisual.COR_RESULTADO_DESTAQUE)
            );
            lblResultado.setFont(TemaVisual.FONTE_RESULTADO_EXIBIDO);
            lblResultado.setText(html);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Digite um valor válido! Exemplo: 100 ou 100,50.",
                "Entrada inválida",
                JOptionPane.WARNING_MESSAGE
            );
            campoValor.requestFocusInWindow();
        }
    }

    private void limparCampos() {
        campoValor.setText("");
        lblResultado.setFont(TemaVisual.FONTE_RESULTADO_INICIAL);
        lblResultado.setText(TEXTO_INICIAL_RESULTADO);
        campoValor.requestFocusInWindow();
    }
}