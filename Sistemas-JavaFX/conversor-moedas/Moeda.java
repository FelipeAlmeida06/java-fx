import java.awt.Color;

public enum Moeda {
    BRL("Real", "BRL", "R$", 1.00, Color.decode("#0284C7")),
    USD("Dólar americano", "USD", "US$", 5.75, Color.decode("#16A34A")),
    EUR("Euro", "EUR", "€", 6.20, Color.decode("#D97706")),
    GBP("Libra esterlina", "GBP", "£", 7.43, Color.decode("#4F46E5")),
    AUD("Dólar australiano", "AUD", "A$", 3.75, Color.decode("#0891B2")),
    CAD("Dólar canadense", "CAD", "C$", 4.00, Color.decode("#9333EA")),
    CHF("Franco suíço", "CHF", "CHF", 6.66, Color.decode("#BE123C"));

    private final String nome;
    private final String sigla;
    private final String simbolo;
    private final double taxaEmReais;
    private final Color cor;

    Moeda(String nome, String sigla, String simbolo, double taxaEmReais, Color cor) {
        this.nome = nome;
        this.sigla = sigla;
        this.simbolo = simbolo;
        this.taxaEmReais = taxaEmReais;
        this.cor = cor;
    }

    public String getNome() {
        return nome;
    }

    public String getSigla() {
        return sigla;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public double getTaxaEmReais() {
        return taxaEmReais;
    }

    public Color getCor() {
        return cor;
    }
}