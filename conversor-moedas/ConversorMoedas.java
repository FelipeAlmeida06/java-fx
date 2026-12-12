// Executar:
// 1. javac -encoding UTF-8 ConversorMoedas.java        
// 2. java ConversorMoedas

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.Locale;

public class ConversorMoedas {

    private static final Color COR_FUNDO = Color.decode("#F4F6F9");
    private static final Color COR_TEXTO_PRINCIPAL = Color.decode("#1E293B");
    private static final Color COR_TEXTO_SECUNDARIO = Color.decode("#475569");
    private static final Color COR_RESULTADO_DESTAQUE = Color.decode("#8B0000");

    private static final Color[] CORES_MOEDAS = {
        Color.decode("#0284C7"), Color.decode("#16A34A"),
        Color.decode("#D97706"), Color.decode("#4F46E5"),
        Color.decode("#0891B2"), Color.decode("#9333EA"),
        Color.decode("#BE123C")
    };

    private static final Color COR_BOTAO_CONVERTER = Color.decode("#0F766E");
    private static final Color COR_BOTAO_LIMPAR = Color.decode("#EAB308");
    private static final Color COR_BOTAO_VOLTAR = Color.decode("#DC2626");

    // Valores em reais correspondentes a uma unidade de cada moeda.
    private static final String[] NOMES = {
        "Real", "Dólar americano", "Euro", "Libra esterlina",
        "Dólar australiano", "Dólar canadense", "Franco suíço"
    };
    private static final String[] SIGLAS = {
        "BRL", "USD", "EUR", "GBP", "AUD", "CAD", "CHF"
    };
    private static final String[] SIMBOLOS = {
        "R$", "US$", "€", "£", "A$", "C$", "CHF"
    };
    private static final double[] TAXAS_EM_REAIS = {
        1.00, 5.75, 6.20, 7.43, 3.75, 4.00, 6.66
    };

    private static final Font FONTE_RESULTADO_INICIAL =
        new Font("Segoe UI", Font.BOLD, 16);
    private static final Font FONTE_RESULTADO_EXIBIDO =
        new Font("Segoe UI", Font.PLAIN, 16);

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame janela = new JFrame("Sistema - Conversor de Moedas");
            janela.setSize(720, 570);
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            janela.setLocationRelativeTo(null);

            CardLayout cardLayout = new CardLayout();
            JPanel painelPrincipal = new JPanel(cardLayout);
            painelPrincipal.setBackground(COR_FUNDO);

            // =========================
            // TELA INICIAL
            // =========================

            JPanel telaInicial = new JPanel(new BorderLayout(10, 18));
            telaInicial.setBackground(COR_FUNDO);
            telaInicial.setBorder(new EmptyBorder(22, 28, 24, 28));

            JLabel titulo = new JLabel(
                "Conversor de Moedas", SwingConstants.CENTER
            );
            titulo.setFont(new Font("Arial", Font.BOLD, 26));
            titulo.setForeground(COR_TEXTO_PRINCIPAL);

            JLabel subtitulo = new JLabel(
                "Selecione a moeda de origem para iniciar a conversão:",
                SwingConstants.CENTER
            );
            subtitulo.setFont(new Font("Arial", Font.PLAIN, 15));
            subtitulo.setForeground(COR_TEXTO_SECUNDARIO);

            JPanel painelTopo = new JPanel(new GridLayout(2, 1, 5, 5));
            painelTopo.setBackground(COR_FUNDO);
            painelTopo.add(titulo);
            painelTopo.add(subtitulo);

            JPanel painelBotoes = new JPanel(new GridLayout(3, 3, 12, 12));
            painelBotoes.setBackground(COR_FUNDO);

            // =========================
            // TELA DE CONVERSÃO
            // =========================

            JPanel telaConversao = new JPanel(new BorderLayout(10, 15));
            telaConversao.setBackground(COR_FUNDO);
            telaConversao.setBorder(new EmptyBorder(20, 26, 20, 26));

            JLabel lblTitulo = new JLabel(
                "Conversão de Moedas", SwingConstants.CENTER
            );
            lblTitulo.setFont(new Font("Arial", Font.BOLD, 23));
            lblTitulo.setForeground(COR_TEXTO_PRINCIPAL);

            JLabel lblMoeda = new JLabel(
                "Digite o valor:", SwingConstants.CENTER
            );
            lblMoeda.setFont(new Font("Arial", Font.BOLD, 15));
            lblMoeda.setForeground(COR_TEXTO_SECUNDARIO);

            JTextField campoValor = new JTextField();
            campoValor.setFont(new Font("Arial", Font.BOLD, 17));
            campoValor.setForeground(COR_TEXTO_PRINCIPAL);
            campoValor.setBackground(Color.WHITE);
            campoValor.setHorizontalAlignment(JTextField.CENTER);
            campoValor.setPreferredSize(new Dimension(220, 40));
            campoValor.setMaximumSize(new Dimension(220, 40));

            JLabel lblResultado = new JLabel(
                "Os resultados aparecerão aqui", SwingConstants.CENTER
            );
            lblResultado.setFont(FONTE_RESULTADO_INICIAL);
            lblResultado.setForeground(COR_TEXTO_PRINCIPAL);

            JPanel painelCampos = new JPanel();
            painelCampos.setLayout(new BoxLayout(painelCampos, BoxLayout.Y_AXIS));
            painelCampos.setBackground(COR_FUNDO);
            painelCampos.setBorder(new EmptyBorder(8, 12, 8, 12));

            lblMoeda.setAlignmentX(Component.CENTER_ALIGNMENT);
            campoValor.setAlignmentX(Component.CENTER_ALIGNMENT);
            lblResultado.setAlignmentX(Component.CENTER_ALIGNMENT);

            painelCampos.add(Box.createVerticalStrut(12));
            painelCampos.add(lblMoeda);
            painelCampos.add(Box.createVerticalStrut(10));
            painelCampos.add(campoValor);
            painelCampos.add(Box.createVerticalStrut(22));
            painelCampos.add(lblResultado);

            JButton btnConverter = criarBotaoAcao(
                "Converter", COR_BOTAO_CONVERTER, Color.WHITE, true
            );
            JButton btnLimpar = criarBotaoAcao(
                "Limpar", COR_BOTAO_LIMPAR, COR_TEXTO_PRINCIPAL, false
            );
            JButton btnVoltar = criarBotaoAcao(
                "Voltar", COR_BOTAO_VOLTAR, Color.WHITE, false
            );

            JPanel painelInferior = new JPanel(new GridLayout(1, 3, 10, 10));
            painelInferior.setBackground(COR_FUNDO);
            painelInferior.setPreferredSize(new Dimension(0, 48));
            painelInferior.add(btnConverter);
            painelInferior.add(btnLimpar);
            painelInferior.add(btnVoltar);

            telaConversao.add(lblTitulo, BorderLayout.NORTH);
            telaConversao.add(painelCampos, BorderLayout.CENTER);
            telaConversao.add(painelInferior, BorderLayout.SOUTH);

            // =========================
            // SELEÇÃO DA MOEDA DE ORIGEM
            // =========================

            final int[] origem = {0};

            for (int i = 0; i < NOMES.length; i++) {
                final int indice = i;
                JButton botao = criarBotaoMoeda(
                    NOMES[i] + " (" + SIGLAS[i] + ")", CORES_MOEDAS[i]
                );
                painelBotoes.add(botao);

                botao.addActionListener(e -> {
                    origem[0] = indice;
                    lblTitulo.setText("Conversão de " + NOMES[indice]);
                    lblTitulo.setForeground(CORES_MOEDAS[indice]);
                    lblMoeda.setText(
                        "Digite o valor em " + NOMES[indice] + " (" +
                        SIGLAS[indice] + "):"
                    );
                    campoValor.setText("");
                    lblResultado.setFont(FONTE_RESULTADO_INICIAL);
                    lblResultado.setText("Os resultados aparecerão aqui");
                    cardLayout.show(painelPrincipal, "conversao");
                    SwingUtilities.invokeLater(campoValor::requestFocusInWindow);
                });
            }

            telaInicial.add(painelTopo, BorderLayout.NORTH);
            telaInicial.add(painelBotoes, BorderLayout.CENTER);

            // =========================
            // AÇÕES DOS BOTÕES
            // =========================

            btnConverter.addActionListener(e -> {
                try {
                    String texto = campoValor.getText().trim()
                        .replace(" ", "").replace(",", ".");
                    double valor = Double.parseDouble(texto);

                    if (!Double.isFinite(valor) || valor < 0) {
                        JOptionPane.showMessageDialog(
                            janela,
                            "Digite um valor numérico válido e não negativo!",
                            "Valor inválido",
                            JOptionPane.WARNING_MESSAGE
                        );
                        campoValor.requestFocusInWindow();
                        return;
                    }

                    int indiceOrigem = origem[0];
                    // Primeiro converte o valor informado para reais.
                    double valorEmReais =
                        valor * TAXAS_EM_REAIS[indiceOrigem];

                    StringBuilder html = new StringBuilder(
                        "<html><div style='text-align:center;" +
                        "font-family:Segoe UI,Arial,sans-serif;font-size:14px;'>"
                    );

                    html.append(String.format(
                        Locale.forLanguageTag("pt-BR"),
                        "<b>%.2f %s</b> equivalem a:<br><br>",
                        valor, SIGLAS[indiceOrigem]
                    ));

                    for (int i = 0; i < NOMES.length; i++) {
                        if (i == indiceOrigem) {
                            continue;
                        }

                        double convertido = valorEmReais / TAXAS_EM_REAIS[i];
                        String cor = toHex(CORES_MOEDAS[i]);

                        html.append(String.format(
                            Locale.US,
                            "<font color='%s'><b>%s (%s):</b></font> " +
                            "<b><font color='%s'>%s %.2f</font></b><br>",
                            cor, NOMES[i], SIGLAS[i],
                            toHex(COR_RESULTADO_DESTAQUE),
                            SIMBOLOS[i], convertido
                        ));
                    }

                    html.append("</div></html>");
                    lblResultado.setFont(FONTE_RESULTADO_EXIBIDO);
                    lblResultado.setText(html.toString());

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                        janela,
                        "Digite um valor válido! Exemplo: 100 ou 100,50.",
                        "Entrada inválida",
                        JOptionPane.WARNING_MESSAGE
                    );
                    campoValor.requestFocusInWindow();
                }
            });

            btnLimpar.addActionListener(e -> {
                campoValor.setText("");
                lblResultado.setFont(FONTE_RESULTADO_INICIAL);
                lblResultado.setText("Os resultados aparecerão aqui");
                campoValor.requestFocusInWindow();
            });

            btnVoltar.addActionListener(e -> {
                campoValor.setText("");
                lblResultado.setText("Os resultados aparecerão aqui");
                cardLayout.show(painelPrincipal, "inicio");
            });

            painelPrincipal.add(telaInicial, "inicio");
            painelPrincipal.add(telaConversao, "conversao");
            cardLayout.show(painelPrincipal, "inicio");

            janela.add(painelPrincipal);
            janela.setVisible(true);
        });
    }

    private static JButton criarBotaoMoeda(String texto, Color corDestaque) {
        JButton botao = new JButton("<html><b>" + texto + "</b></html>");
        botao.setFont(new Font("Arial", Font.BOLD, 14));
        botao.setForeground(corDestaque);
        botao.setBackground(Color.WHITE);
        botao.setBorder(new LineBorder(corDestaque, 2, true));
        botao.setOpaque(true);
        botao.setContentAreaFilled(true);
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }

    private static JButton criarBotaoAcao(
        String texto, Color corFundo, Color corTexto, boolean destaque
    ) {
        JButton botao = new JButton("<html><b>" + texto + "</b></html>");
        botao.setFont(new Font("Arial", destaque ? Font.BOLD : Font.PLAIN, 15));
        botao.setBackground(corFundo);
        botao.setForeground(corTexto);
        botao.setOpaque(true);
        botao.setContentAreaFilled(true);
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }

    private static String toHex(Color cor) {
        return String.format(
            "#%02X%02X%02X", cor.getRed(), cor.getGreen(), cor.getBlue()
        );
    }
}
