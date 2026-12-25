// Classe responsável por criar a janela e conectar os painéis.

import javax.swing.*;
import java.awt.*;

public class InterfaceJogo extends JFrame {
    private JogoAdivinhacao jogo;

    private PainelPrincipal painelPrincipal;
    private PainelCabecalho painelCabecalho;
    private PainelJogo painelJogo;
    private PainelResultado painelResultado;

    public InterfaceJogo() {
        jogo = new JogoAdivinhacao();

        setTitle("Jogo de Adivinhação");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        painelPrincipal = new PainelPrincipal();
        painelCabecalho = new PainelCabecalho();
        painelJogo = new PainelJogo();
        painelResultado = new PainelResultado();

        painelPrincipal.adicionarPainel(painelCabecalho);
        painelPrincipal.adicionarPainel(painelJogo);
        painelPrincipal.adicionarPainel(painelResultado);

        add(painelPrincipal);

        configurarEventos();
        iniciarJogo();

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void configurarEventos() {
        painelJogo.getBotaoVerificar().addActionListener(e -> verificarPalpite());

        painelJogo.getBotaoTentarNovamente().addActionListener(e -> {
            painelJogo.mostrarCampo();
        });

        painelResultado.getBotaoJogarNovamente().addActionListener(e -> iniciarJogo());

        painelJogo.getCampoNumero().addActionListener(e -> verificarPalpite());
    }

    private void atualizarLayoutJanela() {
        painelPrincipal.revalidate();
        painelPrincipal.repaint();
        pack();
    }

    private void iniciarJogo() {
        jogo.reiniciar();
    
        painelJogo.limpar();
        painelResultado.limpar();
    
        painelJogo.atualizarTentativas(0);
        painelJogo.mostrarCampo();
    
        painelCabecalho.atualizarMensagem("Adivinhe o número entre 0 e 20!");
        atualizarLayoutJanela();
    }

    private void verificarPalpite() {
        try {
            int numero = Integer.parseInt(
                painelJogo.getCampoNumero().getText()
            );

            if (numero < 0 || numero > 20) {
                painelResultado.mostrarMensagem(
                    "Digite um número entre 0 e 20."
                );
                return;
            }

            JogoAdivinhacao.Resultado resultado = jogo.verificarPalpite(numero);

            painelJogo.atualizarHistorico(jogo.getHistorico());
            painelJogo.atualizarTentativas(jogo.getTentativas());

            switch (resultado) {
                case ACERTOU:
                    painelCabecalho.atualizarMensagem(
                        "Parabéns! Você acertou!"
                    );
                    finalizarJogo(
                        "VOCÊ VENCEU! Número: " + jogo.getNumeroSorteado()
                    );
                    break;

                case MAIOR:
                    painelResultado.mostrarMensagem(
                        "O número secreto é MAIOR!"
                    );
                    painelJogo.mostrarBotaoTentarNovamente();
                    break;

                case MENOR:
                    painelResultado.mostrarMensagem(
                        "O número secreto é MENOR!"
                    );
                    painelJogo.mostrarBotaoTentarNovamente();
                    break;

                case FIM:
                    finalizarJogo(
                        "FIM DE JOGO! Número: " + jogo.getNumeroSorteado()
                    );
                    break;
            }
            painelJogo.limparCampo();

        } catch (NumberFormatException e) {
            painelResultado.mostrarMensagem(
                "Digite um número válido!"
            );
        }
    }

    private void finalizarJogo(String msg) {
        painelJogo.ocultarCampo();
        painelResultado.limparMensagem();
        painelResultado.mostrarResultado(msg);
        painelResultado.mostrarBotaoJogarNovamente();
        atualizarLayoutJanela();
    }
}