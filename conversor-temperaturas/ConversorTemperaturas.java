// Executar:
// 1. javac -encoding UTF-8 ConversorTemperaturas.java        
// 2. java ConversorTemperaturas

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.Locale;

public class ConversorTemperaturas {

    private static final Color COR_FUNDO = Color.decode("#F4F6F9");
    private static final Color COR_TEXTO_PRINCIPAL = Color.decode("#1E293B");
    private static final Color COR_TEXTO_SECUNDARIO = Color.decode("#475569");
    private static final Color COR_RESULTADO_DESTAQUE = Color.decode("#8B0000");

    private static final Color COR_CELSIUS = Color.decode("#0284C7");
    private static final Color COR_FAHRENHEIT = Color.decode("#D97706");
    private static final Color COR_KELVIN = Color.decode("#4F46E5");

    private static final Color COR_BOTAO_CONVERTER = Color.decode("#0F766E");
    private static final Color COR_BOTAO_LIMPAR = Color.decode("#EAB308");
    private static final Color COR_BOTAO_VOLTAR = Color.decode("#DC2626");

    private static final Font FONTE_RESULTADO_INICIAL = new Font("Segoe UI", Font.BOLD, 16);
    private static final Font FONTE_RESULTADO_EXIBIDO = new Font("Segoe UI", Font.PLAIN, 17);

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame janela = new JFrame("Sistema - Conversor de Temperaturas");
            janela.setSize(580, 430);
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            janela.setLocationRelativeTo(null);

            CardLayout cardLayout = new CardLayout();
            JPanel painelPrincipal = new JPanel(cardLayout);
            painelPrincipal.setBackground(COR_FUNDO);

            // =========================
            // PAGINA INICIAL
            // =========================

            JPanel telaInicial = new JPanel(new BorderLayout(10, 20));
            telaInicial.setBackground(COR_FUNDO);
            telaInicial.setBorder(new EmptyBorder(20, 24, 20, 24));

            JLabel titulo = new JLabel(
                "Conversor de Temperaturas",
                SwingConstants.CENTER
            );
            titulo.setFont(new Font("Arial", Font.BOLD, 24));
            titulo.setForeground(COR_TEXTO_PRINCIPAL);

            JLabel subtitulo = new JLabel(
                "Selecione a escala de temperaturas para iniciar a conversão:",
                SwingConstants.CENTER
            );
            subtitulo.setFont(new Font("Arial", Font.PLAIN, 15));
            subtitulo.setForeground(COR_TEXTO_SECUNDARIO);

            JPanel painelBotoes = new JPanel(new GridLayout(1, 3, 12, 12));
            painelBotoes.setBackground(COR_FUNDO);
            painelBotoes.setPreferredSize(new Dimension(0, 62));

            JButton btnCelsius = criarBotaoEscala("Celsius (°C)", COR_CELSIUS);
            JButton btnFahrenheit = criarBotaoEscala("Fahrenheit (°F)", COR_FAHRENHEIT);
            JButton btnKelvin = criarBotaoEscala("Kelvin (K)", COR_KELVIN);

            painelBotoes.add(btnCelsius);
            painelBotoes.add(btnFahrenheit);
            painelBotoes.add(btnKelvin);

            telaInicial.add(titulo, BorderLayout.NORTH);
            telaInicial.add(subtitulo, BorderLayout.CENTER);
            telaInicial.add(painelBotoes, BorderLayout.SOUTH);

            // =========================
            // TELA DE CONVERSAO
            // =========================

            JPanel telaConversao = new JPanel(new BorderLayout(10, 15));
            telaConversao.setBackground(COR_FUNDO);
            telaConversao.setBorder(new EmptyBorder(20, 24, 20, 24));

            JLabel lblTitulo = new JLabel(
                "Conversão de Temperatura",
                SwingConstants.CENTER
            );
            lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
            lblTitulo.setForeground(COR_TEXTO_PRINCIPAL);

            JLabel lblTemperatura = new JLabel(
                "Digite a temperatura:",
                SwingConstants.CENTER
            );
            lblTemperatura.setFont(new Font("Arial", Font.BOLD, 14));
            lblTemperatura.setForeground(COR_TEXTO_SECUNDARIO);
            lblTemperatura.setAlignmentX(Component.CENTER_ALIGNMENT);

            JTextField campoTemperatura = new JTextField();
            campoTemperatura.setFont(new Font("Arial", Font.BOLD, 16));
            campoTemperatura.setForeground(COR_TEXTO_PRINCIPAL);
            campoTemperatura.setBackground(Color.WHITE);
            campoTemperatura.setHorizontalAlignment(JTextField.CENTER);
            campoTemperatura.setPreferredSize(new Dimension(190, 38));
            campoTemperatura.setMaximumSize(new Dimension(190, 38));
            campoTemperatura.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel lblResultado = new JLabel(
                "Os resultados aparecerão aqui",
                SwingConstants.CENTER
            );
            lblResultado.setFont(FONTE_RESULTADO_INICIAL);
            lblResultado.setForeground(COR_TEXTO_PRINCIPAL);
            lblResultado.setAlignmentX(Component.CENTER_ALIGNMENT);

            JPanel painelCampos = new JPanel();
            painelCampos.setLayout(new BoxLayout(painelCampos, BoxLayout.Y_AXIS));
            painelCampos.setBackground(COR_FUNDO);
            painelCampos.setBorder(new EmptyBorder(8, 12, 8, 12));

            painelCampos.add(Box.createVerticalStrut(10));
            painelCampos.add(lblTemperatura);
            painelCampos.add(Box.createVerticalStrut(10));
            painelCampos.add(campoTemperatura);
            painelCampos.add(Box.createVerticalStrut(22));
            painelCampos.add(lblResultado);

            JButton btnConverter = criarBotaoAcao(
                "Converter",
                COR_BOTAO_CONVERTER,
                Color.WHITE,
                true
            );
            JButton btnLimpar = criarBotaoAcao(
                "Limpar",
                COR_BOTAO_LIMPAR,
                COR_TEXTO_PRINCIPAL,
                false
            );
            JButton btnVoltar = criarBotaoAcao(
                "Voltar",
                COR_BOTAO_VOLTAR,
                COR_TEXTO_PRINCIPAL,
                false
            );

            JPanel painelInferior = new JPanel(new GridLayout(1, 3, 10, 10));
            painelInferior.setBackground(COR_FUNDO);
            painelInferior.setPreferredSize(new Dimension(0, 46));

            painelInferior.add(btnConverter);
            painelInferior.add(btnLimpar);
            painelInferior.add(btnVoltar);

            telaConversao.add(lblTitulo, BorderLayout.NORTH);
            telaConversao.add(painelCampos, BorderLayout.CENTER);
            telaConversao.add(painelInferior, BorderLayout.SOUTH);

            // =========================
            // SELECAO DE ESCALA
            // =========================

            final String[] origem = {"Celsius"};

            btnCelsius.addActionListener(e -> abrirTelaConversao(
                "Celsius", "Conversão de Celsius",
                "Digite a temperatura em Celsius (°C):", COR_CELSIUS,
                origem, lblTitulo, lblTemperatura, campoTemperatura,
                lblResultado, cardLayout, painelPrincipal
            ));

            btnFahrenheit.addActionListener(e -> abrirTelaConversao(
                "Fahrenheit", "Conversão de Fahrenheit",
                "Digite a temperatura em Fahrenheit (°F):", COR_FAHRENHEIT,
                origem, lblTitulo, lblTemperatura, campoTemperatura,
                lblResultado, cardLayout, painelPrincipal
            ));

            btnKelvin.addActionListener(e -> abrirTelaConversao(
                "Kelvin", "Conversão de Kelvin",
                "Digite a temperatura em Kelvin (K):", COR_KELVIN,
                origem, lblTitulo, lblTemperatura, campoTemperatura,
                lblResultado, cardLayout, painelPrincipal
            ));

            // =========================
            // ACOES DOS BOTOES
            // =========================

            btnConverter.addActionListener(e -> {
                try {
                    double valor = Double.parseDouble(
                        campoTemperatura.getText().trim().replace(",", ".")
                    );

                    double celsius;
                    switch (origem[0]) {
                        case "Fahrenheit":
                            celsius = (valor - 32) * 5 / 9;
                            break;
                        case "Kelvin":
                            celsius = valor - 273.15;
                            break;
                        default:
                            celsius = valor;
                    }

                    if (celsius < -273.15) {
                        JOptionPane.showMessageDialog(
                            janela,
                            "Temperatura abaixo do zero absoluto!"
                        );
                        campoTemperatura.requestFocusInWindow();
                        return;
                    }

                    double fahrenheit = (celsius * 9 / 5) + 32;
                    double kelvin = celsius + 273.15;

                    String htmlResultado;
                    if (origem[0].equals("Celsius")) {
                        htmlResultado = montarHtmlResultado(
                            valor, "Celsius", COR_CELSIUS,
                            fahrenheit, "Fahrenheit", "°F", COR_FAHRENHEIT,
                            kelvin, "Kelvin", "K", COR_KELVIN
                        );
                    } else if (origem[0].equals("Fahrenheit")) {
                        htmlResultado = montarHtmlResultado(
                            valor, "Fahrenheit", COR_FAHRENHEIT,
                            celsius, "Celsius", "°C", COR_CELSIUS,
                            kelvin, "Kelvin", "K", COR_KELVIN
                        );
                    } else {
                        htmlResultado = montarHtmlResultado(
                            valor, "Kelvin", COR_KELVIN,
                            celsius, "Celsius", "°C", COR_CELSIUS,
                            fahrenheit, "Fahrenheit", "°F", COR_FAHRENHEIT
                        );
                    }

                    lblResultado.setFont(FONTE_RESULTADO_EXIBIDO);
                    lblResultado.setText(htmlResultado);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                        janela,
                        "Digite uma temperatura válida!"
                    );
                    campoTemperatura.requestFocusInWindow();
                }
            });

            btnLimpar.addActionListener(e -> {
                campoTemperatura.setText("");
                lblResultado.setText("Resultado:");
                campoTemperatura.requestFocusInWindow();
            });

            btnVoltar.addActionListener(e -> {
                campoTemperatura.setText("");
                lblResultado.setText("Resultado:");
                cardLayout.show(painelPrincipal, "inicio");
            });

            // =========================
            // ADICIONAR AS TELAS
            // =========================

            painelPrincipal.add(telaInicial, "inicio");
            painelPrincipal.add(telaConversao, "conversao");

            cardLayout.show(painelPrincipal, "inicio");

            janela.add(painelPrincipal);
            janela.setVisible(true);
        });
    }

    private static void abrirTelaConversao(
        String escala,
        String tituloTexto,
        String instrucaoTexto,
        Color corEscala,
        String[] origem,
        JLabel lblTitulo,
        JLabel lblTemperatura,
        JTextField campoTemperatura,
        JLabel lblResultado,
        CardLayout cardLayout,
        JPanel painelPrincipal
    ) {
        origem[0] = escala;
        lblTitulo.setText(tituloTexto);
        lblTitulo.setForeground(corEscala);
        lblTemperatura.setText(instrucaoTexto);
        campoTemperatura.setText("");
        lblResultado.setFont(FONTE_RESULTADO_INICIAL);
        lblResultado.setText("Resultado:");

        cardLayout.show(painelPrincipal, "conversao");
        SwingUtilities.invokeLater(campoTemperatura::requestFocusInWindow);
    }

    private static JButton criarBotaoEscala(String texto, Color corDestaque) {
        JButton botao = new JButton("<html><b>" + texto + "</b></html>");
        botao.setFont(new Font("Arial", Font.BOLD, 15));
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
        String texto,
        Color corFundo,
        Color corTexto,
        boolean destaque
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

    private static String montarHtmlResultado(
        double valorOriginal,
        String nomeOrigem,
        Color corOrigem,
        double conv1,
        String destino1,
        String unidade1,
        Color corDestino1,
        double conv2,
        String destino2,
        String unidade2,
        Color corDestino2
    ) {
        String hexOrigem = toHex(corOrigem);
        String hexDestino1 = toHex(corDestino1);
        String hexDestino2 = toHex(corDestino2);
        String hexValor = toHex(COR_RESULTADO_DESTAQUE);

        // Exemplo de adaptação conforme a temperatura convertida (em °C)
        boolean temperaturaExtrema = Math.abs(conv1) >= 100 || Math.abs(conv2) >= 100;
        int tamanhoValorPx = temperaturaExtrema ? 16 : 15;

        return String.format(
            Locale.ROOT,    // para formatação '.'
            "<html><div style='text-align:center; font-family:\"Segoe UI\", Arial, sans-serif; font-size:15px;'>"
            + "A temperatura %.2f <b><font color='%s'>%s</font></b> em "
            + "<b><font color='%s'>%s</font></b> é:<br>"
            + "<span style='font-size:%dpx;'><b><font color='%s'>%.2f %s</font></b></span><br><br>"
            + "A temperatura %.2f <b><font color='%s'>%s</font></b> em "
            + "<b><font color='%s'>%s</font></b> é:<br>"
            + "<span style='font-size:%dpx;'><b><font color='%s'>%.2f %s</font></b></span>"
            + "</div></html>",
            valorOriginal, hexOrigem, nomeOrigem, hexDestino1, destino1,
            tamanhoValorPx, hexValor, conv1, unidade1,
            valorOriginal, hexOrigem, nomeOrigem, hexDestino2, destino2,
            tamanhoValorPx, hexValor, conv2, unidade2
        );
    }

    private static String toHex(Color cor) {
        return String.format("#%02X%02X%02X", cor.getRed(), cor.getGreen(), cor.getBlue());
    }
}