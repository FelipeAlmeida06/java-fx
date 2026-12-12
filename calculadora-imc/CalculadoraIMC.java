// Executar:
// 1. javac -encoding UTF-8 CalculadoraIMC.java
// 2. java CalculadoraIMC

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.Locale;

public class CalculadoraIMC {

    private static final Color COR_FUNDO = Color.decode("#F4F6F9");
    private static final Color COR_CARD = Color.WHITE;
    private static final Color COR_TEXTO = Color.decode("#1E293B");
    private static final Color COR_SECUNDARIA = Color.decode("#475569");
    private static final Color COR_DESTAQUE = Color.decode("#0F766E");
    private static final Color COR_INFO = Color.decode("#2563EB");

    private static final String TELA_CALCULADORA = "CALCULADORA";
    private static final String TELA_EXPLICACAO = "EXPLICACAO";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> criarJanela());
    }

    private static void criarJanela() {
        JFrame janela = new JFrame("Sistema - Calculadora de IMC");
        janela.setSize(680, 560);
        janela.setMinimumSize(new Dimension(560, 500));
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);

        CardLayout cardLayout = new CardLayout();
        JPanel containerTelas = new JPanel(cardLayout);
        containerTelas.setBackground(COR_FUNDO);

        JPanel telaCalculadora = criarTelaCalculadora(janela, cardLayout, containerTelas);
        JPanel telaExplicacao = criarTelaExplicacao(cardLayout, containerTelas);

        containerTelas.add(telaCalculadora, TELA_CALCULADORA);
        containerTelas.add(telaExplicacao, TELA_EXPLICACAO);

        cardLayout.show(containerTelas, TELA_CALCULADORA);

        janela.add(containerTelas);
        janela.setVisible(true);
    }

    private static JPanel criarTelaCalculadora(
        JFrame janela, CardLayout cardLayout, JPanel containerTelas
    ) {
        JPanel painel = new JPanel(new BorderLayout(12, 16));
        painel.setBackground(COR_FUNDO);
        painel.setBorder(new EmptyBorder(24, 28, 24, 28));

        JLabel titulo = new JLabel("Calculadora de IMC", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setForeground(COR_TEXTO);

        JLabel subtitulo = new JLabel(
            "Informe seu peso e sua altura para calcular o IMC.",
            SwingConstants.CENTER
        );
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitulo.setForeground(COR_SECUNDARIA);

        JPanel painelTopo = new JPanel(new GridLayout(2, 1, 5, 5));
        painelTopo.setBackground(COR_FUNDO);
        painelTopo.add(titulo);
        painelTopo.add(subtitulo);

        JPanel painelCampos = new JPanel(new GridBagLayout());
        painelCampos.setBackground(COR_FUNDO);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(9, 8, 9, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblPeso = criarRotulo("Peso (em kg):");
        JTextField campoPeso = criarCampo();
        JLabel lblAltura = criarRotulo("Altura (em m):");
        JTextField campoAltura = criarCampo();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        painelCampos.add(lblPeso, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        painelCampos.add(campoPeso, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        painelCampos.add(lblAltura, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        painelCampos.add(campoAltura, gbc);

        JLabel lblResultado = new JLabel(
            "Seu resultado aparecerá aqui.", SwingConstants.CENTER
        );
        lblResultado.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblResultado.setForeground(COR_TEXTO);

        JLabel lblOrientacao = new JLabel(
            "Exemplo: peso 70,5 kg e altura 1,75 m",
            SwingConstants.CENTER
        );
        lblOrientacao.setFont(new Font("Arial", Font.ITALIC, 13));
        lblOrientacao.setForeground(COR_SECUNDARIA);

        JPanel painelCentro = new JPanel();
        painelCentro.setLayout(new BoxLayout(painelCentro, BoxLayout.Y_AXIS));
        painelCentro.setBackground(COR_FUNDO);
        painelCentro.add(painelCampos);
        painelCentro.add(Box.createVerticalStrut(12));
        lblOrientacao.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelCentro.add(lblOrientacao);
        painelCentro.add(Box.createVerticalStrut(24));
        lblResultado.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelCentro.add(lblResultado);

        JButton btnCalcular = criarBotao("Calcular IMC", COR_DESTAQUE, Color.WHITE);
        JButton btnLimpar = criarBotao(
            "Limpar", Color.decode("#EAB308"), COR_TEXTO
        );
        JButton btnSair = criarBotao(
            "Sair", Color.decode("#DC2626"), Color.WHITE
        );
        JButton btnEntenda = criarBotao(
            "Entenda como calculamos seu IMC", COR_INFO, Color.WHITE
        );

        JPanel linhaSuperior = new JPanel(new GridLayout(1, 3, 10, 10));
        linhaSuperior.setBackground(COR_FUNDO);
        linhaSuperior.setPreferredSize(new Dimension(0, 44));
        linhaSuperior.add(btnCalcular);
        linhaSuperior.add(btnLimpar);
        linhaSuperior.add(btnSair);

        btnEntenda.setPreferredSize(new Dimension(0, 44));

        JPanel painelBotoes = new JPanel(new BorderLayout(0, 10));
        painelBotoes.setBackground(COR_FUNDO);
        painelBotoes.add(linhaSuperior, BorderLayout.NORTH);
        painelBotoes.add(btnEntenda, BorderLayout.CENTER);

        btnCalcular.addActionListener(e -> {
            try {
                double peso = lerNumero(campoPeso.getText());
                double altura = lerNumero(campoAltura.getText());

                if (!Double.isFinite(peso) || !Double.isFinite(altura)
                    || peso <= 0 || altura <= 0) {
                    mostrarErro(janela,
                        "Peso e altura devem ser números maiores que zero.");
                    return;
                }

                if (peso > 1000 || altura > 3) {
                    mostrarErro(janela,
                        "Confira os valores informados. Use peso em kg e altura em metros.");
                    return;
                }

                double imc = peso / (altura * altura);
                String classificacao = classificar(imc);

                lblResultado.setForeground(corClassificacao(imc));
                lblResultado.setText(String.format(
                    Locale.forLanguageTag("pt-BR"),
                    "<html><div style='text-align:center;'>" +
                    "Seu IMC é: <font color='%s'><b>%.2f</b></font><br>" +
                    "Classificação: <b>%s</b></div></html>",
                    toHex(corClassificacao(imc)), imc, classificacao
                ));
            } catch (NumberFormatException ex) {
                mostrarErro(janela,
                    "Digite valores numéricos válidos. Exemplo: 70,5 e 1,75.");
            }
        });

        btnLimpar.addActionListener(e -> {
            campoPeso.setText("");
            campoAltura.setText("");
            lblResultado.setForeground(COR_TEXTO);
            lblResultado.setText("Seu resultado aparecerá aqui.");
            campoPeso.requestFocusInWindow();
        });

        btnSair.addActionListener(e -> janela.dispose());

        btnEntenda.addActionListener(e ->
            cardLayout.show(containerTelas, TELA_EXPLICACAO)
        );

        painel.add(painelTopo, BorderLayout.NORTH);
        painel.add(painelCentro, BorderLayout.CENTER);
        painel.add(painelBotoes, BorderLayout.SOUTH);

        return painel;
    }

    private static JPanel criarTelaExplicacao(
        CardLayout cardLayout, JPanel containerTelas
    ) {
        JPanel painel = new JPanel(new BorderLayout(12, 16));
        painel.setBackground(COR_FUNDO);
        painel.setBorder(new EmptyBorder(24, 28, 24, 28));

        JLabel titulo = new JLabel(
            "Entenda como calculamos seu IMC", SwingConstants.CENTER
        );
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(COR_TEXTO);

        JEditorPane areaTexto = new JEditorPane();
        areaTexto.setContentType("text/html");
        areaTexto.setEditable(false);
        areaTexto.setBackground(COR_CARD);
        areaTexto.setBorder(new EmptyBorder(14, 16, 14, 16));
        areaTexto.setText(
            "<html><body style='font-family: Arial, sans-serif; color: #1E293B; font-size: 13px;'>"
            + "<p style='margin-top: 0;'>O <b>Índice de Massa Corporal (IMC)</b> é calculado dividindo "
            + "o <b>peso (em quilogramas)</b> pela <b>altura ao quadrado (em metros)</b>:</p>"
            + "<div style='text-align: center; background: #F1F5F9; padding: 10px; "
            + "border-radius: 6px; margin: 10px 0;'>"
            + "<b>IMC = peso / (altura &times; altura)</b>"
            + "</div>"
            + "<p><b>Como o sistema processa os valores:</b></p>"
            + "<ul style='margin-top: 4px; padding-left: 20px;'>"
            + "<li>Converte vírgulas para ponto (ex.: <code>70,5</code> &rarr; <code>70.5</code>).</li>"
            + "<li>Exige números finitos maiores que zero, com peso até 1000 kg e altura até 3 m.</li>"
            + "<li>Exibe o resultado formatado com <b>2 casas decimais</b> no padrão <code>pt-BR</code>.</li>"
            + "</ul>"
            + "<p><b>Faixas de classificação adotadas:</b></p>"
            + "<ul style='margin-top: 4px; padding-left: 20px; margin-bottom: 0;'>"
            + "<li>Menor que 18,5: <b>Abaixo do peso</b></li>"
            + "<li>18,5 a 24,99: <b>Peso adequado</b></li>"
            + "<li>25,0 a 29,99: <b>Sobrepeso</b></li>"
            + "<li>30,0 a 34,99: <b>Obesidade grau I</b></li>"
            + "<li>35,0 a 39,99: <b>Obesidade grau II</b></li>"
            + "<li>40,0 ou mais: <b>Obesidade grau III</b></li>"
            + "</ul>"
            + "</body></html>"
        );
        areaTexto.setCaretPosition(0);

        JScrollPane scrollPane = new JScrollPane(areaTexto);
        scrollPane.setBorder(new LineBorder(Color.decode("#CBD5E1"), 1, true));

        JButton btnVoltar = criarBotao(
            "Voltar para a calculadora de IMC", COR_DESTAQUE, Color.WHITE
        );
        btnVoltar.setPreferredSize(new Dimension(0, 44));
        btnVoltar.addActionListener(e ->
            cardLayout.show(containerTelas, TELA_CALCULADORA)
        );

        painel.add(titulo, BorderLayout.NORTH);
        painel.add(scrollPane, BorderLayout.CENTER);
        painel.add(btnVoltar, BorderLayout.SOUTH);

        return painel;
    }

    private static double lerNumero(String texto) {
        return Double.parseDouble(texto.trim().replace(",", "."));
    }

    private static String classificar(double imc) {
        if (imc < 18.5) return "Abaixo do peso";
        if (imc < 25.0) return "Peso adequado";
        if (imc < 30.0) return "Sobrepeso";
        if (imc < 35.0) return "Obesidade grau I";
        if (imc < 40.0) return "Obesidade grau II";
        return "Obesidade grau III";
    }

    private static Color corClassificacao(double imc) {
        if (imc < 18.5) return Color.decode("#D97706");
        if (imc < 25.0) return Color.decode("#15803D");
        if (imc < 30.0) return Color.decode("#D97706");
        return Color.decode("#B91C1C");
    }

    private static JLabel criarRotulo(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setForeground(COR_SECUNDARIA);
        return label;
    }

    private static JTextField criarCampo() {
        JTextField campo = new JTextField(14);
        campo.setPreferredSize(new Dimension(260, 34));
        campo.setFont(new Font("Arial", Font.PLAIN, 16));
        campo.setHorizontalAlignment(JTextField.CENTER);
        campo.setBackground(Color.WHITE);
        campo.setBorder(new LineBorder(Color.decode("#CBD5E1"), 1, true));
        return campo;
    }

    private static JButton criarBotao(
        String texto, Color fundo, Color frente
    ) {
        JButton botao = new JButton("<html><b>" + texto + "</b></html>");
        botao.setFont(new Font("Arial", Font.BOLD, 14));
        botao.setForeground(frente);
        botao.setBackground(fundo);
        botao.setOpaque(true);
        botao.setContentAreaFilled(true);
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }

    private static void mostrarErro(JFrame janela, String mensagem) {
        JOptionPane.showMessageDialog(
            janela, mensagem, "Entrada inválida",
            JOptionPane.WARNING_MESSAGE
        );
    }

    private static String toHex(Color cor) {
        return String.format(
            "#%02X%02X%02X", cor.getRed(), cor.getGreen(), cor.getBlue()
        );
    }
}