// Executar:
// 1. javac -encoding UTF-8 *.java
// 2. java IniciarJogo

import javax.swing.SwingUtilities;

public class IniciarJogo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new InterfaceJogo();
        });
    }
}