import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class TelaExplicacao extends JPanel {
    
    public TelaExplicacao(Runnable aoVoltar) {
        setLayout(new BorderLayout(12, 16));
        setBackground(TemaUI.COR_FUNDO);
        setBorder(new EmptyBorder(24, 28, 24, 28));

        JLabel titulo = new JLabel(
            "Entenda como calculamos seu IMC", SwingConstants.CENTER
        );
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(TemaUI.COR_TEXTO);

        JEditorPane areaTexto = new JEditorPane();
        areaTexto.setContentType("text/html");
        areaTexto.setEditable(false);
        areaTexto.setBackground(TemaUI.COR_CARD);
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
        scrollPane.setBorder(new LineBorder(TemaUI.COR_BORDA, 1, true));

        JButton btnVoltar = TemaUI.criarBotao(
            "Voltar para a calculadora de IMC", TemaUI.COR_DESTAQUE, Color.WHITE
        );
        btnVoltar.setPreferredSize(new Dimension(0, 44));
        btnVoltar.addActionListener(e -> aoVoltar.run());

        add(titulo, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(btnVoltar, BorderLayout.SOUTH);
    }
}