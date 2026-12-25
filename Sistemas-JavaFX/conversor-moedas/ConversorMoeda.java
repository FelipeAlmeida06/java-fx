import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class ConversorMoeda {

    public record ResultadoConversao(
        Moeda origem,
        double valorOriginal,
        Map<Moeda, Double> valoresConvertidos
    ) {}

    public double parseValor(String texto) {
        String normalizado = texto.trim().replace(" ", "").replace(",", ".");
        return Double.parseDouble(normalizado);
    }

    public boolean ehValorValido(double valor) {
        return Double.isFinite(valor) && valor >= 0;
    }

    public ResultadoConversao converter(Moeda origem, double valor) {
        double valorEmReais = valor * origem.getTaxaEmReais();
        Map<Moeda, Double> convertidos = new LinkedHashMap<>();

        for (Moeda destino : Moeda.values()) {
            if (destino == origem) {
                continue;
            }
            convertidos.put(destino, valorEmReais / destino.getTaxaEmReais());
        }

        return new ResultadoConversao(origem, valor, convertidos);
    }

    public String montarHtmlResultado(ResultadoConversao resultado, String hexValorDestaque) {
        StringBuilder html = new StringBuilder(
            "<html><div style='text-align:center;"
            + "font-family:Segoe UI,Arial,sans-serif;font-size:14px;'>"
        );

        html.append(String.format(
            Locale.forLanguageTag("pt-BR"),
            "<b>%.2f %s</b> equivalem a:<br><br>",
            resultado.valorOriginal(),
            resultado.origem().getSigla()
        ));

        for (Map.Entry<Moeda, Double> entry : resultado.valoresConvertidos().entrySet()) {
            Moeda destino = entry.getKey();
            double valorConvertido = entry.getValue();
            String corDestino = TemaVisual.toHex(destino.getCor());

            html.append(String.format(
                Locale.US,
                "<font color='%s'><b>%s (%s):</b></font> "
                + "<b><font color='%s'>%s %.2f</font></b><br>",
                corDestino,
                destino.getNome(),
                destino.getSigla(),
                hexValorDestaque,
                destino.getSimbolo(),
                valorConvertido
            ));
        }

        html.append("</div></html>");
        return html.toString();
    }
}