import java.awt.Color;

public enum EscalaTemperatura {
    CELSIUS("Celsius", "°C", Color.decode("#0284C7")),
    FAHRENHEIT("Fahrenheit", "°F", Color.decode("#D97706")),
    KELVIN("Kelvin", "K", Color.decode("#4F46E5"));

    private final String nome;
    private final String simbolo;
    private final Color cor;

    EscalaTemperatura(String nome, String simbolo, Color cor) {
        this.nome = nome;
        this.simbolo = simbolo;
        this.cor = cor;
    }

    public String getNome() {
        return nome;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public Color getCor() {
        return cor;
    }
}