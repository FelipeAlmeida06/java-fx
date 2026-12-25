import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Locale;

public class TelaCalculadora extends JPanel {
    private static final String TEXTO_RESULTADO_PADRAO = "Seu resultado aparecerá aqui.";

    public TelaCalculadora(Window janelaPai, Runnable aoAbrirExplicacao) {
        setLayout(new BorderLayout(12, 16));
        setBackground(TemaUI.COR_FUNDO);
        setBorder(new EmptyBorder(24, 28, 24, 28));

        JLabel titulo = new JLabel("Calculadora de IMC", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setForeground(TemaUI.COR_TEXTO);

        JLabel subtitulo = new JLabel(
            "Informe seu peso e sua altura para calcular o IMC.",
            SwingConstants.CENTER
        );
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitulo.setForeground(TemaUI.COR_SECUNDARIA);

        JPanel painelTopo = new JPanel(new GridLayout(2, 1, 5, 5));
        painelTopo.setBackground(TemaUI.COR_FUNDO);
        painelTopo.add(titulo);
        painelTopo.add(subtitulo);

        JPanel painelCampos = new JPanel(new GridBagLayout());
        painelCampos.setBackground(TemaUI.COR_FUNDO);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(9, 8, 9, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblPeso = TemaUI.criarRotulo("Peso (em kg):");
        JTextField campoPeso = TemaUI.criarCampo();
        JLabel lblAltura = TemaUI.criarRotulo("Altura (em m):");
        JTextField campoAltura = TemaUI.criarCampo();

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        painelCampos.add(lblPeso, gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        painelCampos.add(campoPeso, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        painelCampos.add(lblAltura, gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        painelCampos.add(campoAltura, gbc);

        JLabel lblResultado = new JLabel(TEXTO_RESULTADO_PADRAO, SwingConstants.CENTER);
        lblResultado.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblResultado.setForeground(TemaUI.COR_TEXTO);

        JLabel lblOrientacao = new JLabel(
            "Exemplo: peso 70,5 kg e altura 1,75 m",
            SwingConstants.CENTER
        );
        lblOrientacao.setFont(new Font("Arial", Font.ITALIC, 13));
        lblOrientacao.setForeground(TemaUI.COR_SECUNDARIA);

        JPanel painelCentro = new JPanel();
        painelCentro.setLayout(new BoxLayout(painelCentro, BoxLayout.Y_AXIS));
        painelCentro.setBackground(TemaUI.COR_FUNDO);
        painelCentro.add(painelCampos);
        painelCentro.add(Box.createVerticalStrut(12));
        lblOrientacao.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelCentro.add(lblOrientacao);
        painelCentro.add(Box.createVerticalStrut(24));
        lblResultado.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelCentro.add(lblResultado);

        JButton btnCalcular = TemaUI.criarBotao("Calcular IMC", TemaUI.COR_DESTAQUE, Color.WHITE);
        JButton btnLimpar = TemaUI.criarBotao("Limpar", TemaUI.COR_ALERTA, TemaUI.COR_TEXTO);
        JButton btnSair = TemaUI.criarBotao("Sair", TemaUI.COR_ERRO, Color.WHITE);
        JButton btnEntenda = TemaUI.criarBotao(
            "Entenda como calculamos seu IMC", TemaUI.COR_INFO, Color.WHITE
        );

        JPanel linhaSuperior = new JPanel(new GridLayout(1, 3, 10, 10));
        linhaSuperior.setBackground(TemaUI.COR_FUNDO);
        linhaSuperior.setPreferredSize(new Dimension(0, 44));
        linhaSuperior.add(btnCalcular);
        linhaSuperior.add(btnLimpar);
        linhaSuperior.add(btnSair);

        btnEntenda.setPreferredSize(new Dimension(0, 44));

        JPanel painelBotoes = new JPanel(new BorderLayout(0, 10));
        painelBotoes.setBackground(TemaUI.COR_FUNDO);
        painelBotoes.add(linhaSuperior, BorderLayout.NORTH);
        painelBotoes.add(btnEntenda, BorderLayout.CENTER);

        btnCalcular.addActionListener(e -> {
            try {
                double peso = IMC.lerNumero(campoPeso.getText());
                double altura = IMC.lerNumero(campoAltura.getText());
                IMC.Resultado resultado = IMC.calcular(peso, altura);

                lblResultado.setForeground(resultado.cor());
                lblResultado.setText(String.format(
                    Locale.forLanguageTag("pt-BR"),
                    "<html><div style='text-align:center;'>"
                    + "Seu IMC é: <font color='%s'><b>%.2f</b></font><br>"
                    + "Classificação: <b>%s</b></div></html>",
                    TemaUI.toHex(resultado.cor()), resultado.imc(), resultado.classificacao()
                ));
            } catch (NumberFormatException ex) {
                mostrarErro(janelaPai, "Digite valores numéricos válidos. Exemplo: 70,5 e 1,75.");
            } catch (IllegalArgumentException ex) {
                mostrarErro(janelaPai, ex.getMessage());
            }
        });

        btnLimpar.addActionListener(e -> {
            campoPeso.setText("");
            campoAltura.setText("");
            lblResultado.setForeground(TemaUI.COR_TEXTO);
            lblResultado.setText(TEXTO_RESULTADO_PADRAO);
            campoPeso.requestFocusInWindow();
        });

        btnSair.addActionListener(e -> janelaPai.dispose());
        btnEntenda.addActionListener(e -> aoAbrirExplicacao.run());

        add(painelTopo, BorderLayout.NORTH);
        add(painelCentro, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);
    }

    private static void mostrarErro(Component pai, String mensagem) {
        JOptionPane.showMessageDialog(
            pai, mensagem, "Entrada inválida", JOptionPane.WARNING_MESSAGE
        );
    }
}