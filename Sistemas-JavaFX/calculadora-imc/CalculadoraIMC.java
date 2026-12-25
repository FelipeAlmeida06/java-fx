// Executar:
// 1. javac -encoding UTF-8 CalculadoraIMC.java
// 2. java CalculadoraIMC

import javax.swing.SwingUtilities;

public class CalculadoraIMC {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JanelaPrincipal().setVisible(true));
    }
}