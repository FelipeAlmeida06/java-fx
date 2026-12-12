import java.util.Locale;

public class Conversor {

    public static final double ZERO_ABSOLUTO_CELSIUS = -273.15;

    public record ResultadoConversao(
        EscalaTemperatura origem,
        double valorOriginal,
        double celsius,
        double fahrenheit,
        double kelvin
    ) {}

    public double parseValor(String texto) {
        return Double.parseDouble(texto.trim().replace(",", "."));
    }

    public double paraCelsius(EscalaTemperatura origem, double valor) {
        return switch (origem) {
            case FAHRENHEIT -> (valor - 32.0) * 5.0 / 9.0;
            case KELVIN -> valor - 273.15;
            case CELSIUS -> valor;
        };
    }

    public boolean estaAbaixoDoZeroAbsoluto(double celsius) {
        return celsius < ZERO_ABSOLUTO_CELSIUS;
    }

    public ResultadoConversao converter(EscalaTemperatura origem, double valor) {
        double celsius = paraCelsius(origem, valor);
        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
        double kelvin = celsius + 273.15;
        return new ResultadoConversao(origem, valor, celsius, fahrenheit, kelvin);
    }

    public String montarHtmlResultado(ResultadoConversao r, String hexValorDestaque) {
        EscalaTemperatura destino1;
        double conv1;
        EscalaTemperatura destino2;
        double conv2;

        switch (r.origem()) {
            case FAHRENHEIT -> {
                destino1 = EscalaTemperatura.CELSIUS;
                conv1 = r.celsius();
                destino2 = EscalaTemperatura.KELVIN;
                conv2 = r.kelvin();
            }
            case KELVIN -> {
                destino1 = EscalaTemperatura.CELSIUS;
                conv1 = r.celsius();
                destino2 = EscalaTemperatura.FAHRENHEIT;
                conv2 = r.fahrenheit();
            }
            default -> {
                destino1 = EscalaTemperatura.FAHRENHEIT;
                conv1 = r.fahrenheit();
                destino2 = EscalaTemperatura.KELVIN;
                conv2 = r.kelvin();
            }
        }

        String hexOrigem = TemaVisual.toHex(r.origem().getCor());
        String hexDestino1 = TemaVisual.toHex(destino1.getCor());
        String hexDestino2 = TemaVisual.toHex(destino2.getCor());

        boolean temperaturaExtrema = Math.abs(conv1) >= 100 || Math.abs(conv2) >= 100;
        int tamanhoValorPx = temperaturaExtrema ? 16 : 15;

        return String.format(
            Locale.ROOT,
            "<html><div style='text-align:center; font-family:\"Segoe UI\", Arial, sans-serif; font-size:15px;'>"
            + "A temperatura %.2f <b><font color='%s'>%s</font></b> em "
            + "<b><font color='%s'>%s</font></b> é:<br>"
            + "<span style='font-size:%dpx;'><b><font color='%s'>%.2f %s</font></b></span><br><br>"
            + "A temperatura %.2f <b><font color='%s'>%s</font></b> em "
            + "<b><font color='%s'>%s</font></b> é:<br>"
            + "<span style='font-size:%dpx;'><b><font color='%s'>%.2f %s</font></b></span>"
            + "</div></html>",
            r.valorOriginal(), hexOrigem, r.origem().getNome(), hexDestino1, destino1.getNome(),
            tamanhoValorPx, hexValorDestaque, conv1, destino1.getSimbolo(),
            r.valorOriginal(), hexOrigem, r.origem().getNome(), hexDestino2, destino2.getNome(),
            tamanhoValorPx, hexValorDestaque, conv2, destino2.getSimbolo()
        );
    }
}