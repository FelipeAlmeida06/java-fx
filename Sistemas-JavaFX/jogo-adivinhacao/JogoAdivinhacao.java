import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class JogoAdivinhacao {
    private int numeroSorteado;
    private int tentativas;

    private Random random;

    private List<Integer> historico;

    // Resultados possíveis de uma tentativa
    public enum Resultado {
        ACERTOU,
        MAIOR,
        MENOR,
        FIM
    }

    // Construtor
    public JogoAdivinhacao() {
        random = new Random();
        historico = new ArrayList<>();

        reiniciar();
    }

    // Inicia ou reinicia uma partida
    public void reiniciar() {
        numeroSorteado = random.nextInt(21);
        tentativas = 0;
        historico.clear();
    }

    // Verifica o palpite informado
    public Resultado verificarPalpite(int numero) {

        // Validação
        if (numero < 0 || numero > 20) {
            throw new IllegalArgumentException(
                "Digite um número entre 0 e 20."
            );
        }

        // Impede palpites após o fim do jogo
        if (tentativas >= 3) {
            return Resultado.FIM;
        }

        // Registra tentativa
        tentativas++;

        historico.add(numero);
        // Verifica se acertou
        if (numero == numeroSorteado) {
            return Resultado.ACERTOU;
        }

        // Verifica se o número secreto é maior
        if (numero < numeroSorteado) {

            if (tentativas == 3) {
                return Resultado.FIM;
            }
            return Resultado.MAIOR;
        }

        // Verifica se o número secreto é menor
        if (tentativas == 3) {
            return Resultado.FIM;
        }
        return Resultado.MENOR;
    }

    // Retorna tentativas realizadas
    public int getTentativas() {
        return tentativas;
    }

    // Retorna tentativas restantes
    public int getTentativasRestantes() {
        return 3 - tentativas;
    }

    // Retorna o número sorteado
    public int getNumeroSorteado() {
        return numeroSorteado;
    }

    // Retorna o histórico de palpites
    public List<Integer> getHistorico() {
        return new ArrayList<>(historico);
    }

    // Retorna o número máximo de tentativas
    public int getMaxTentativas() {
        return 3;
    }
}