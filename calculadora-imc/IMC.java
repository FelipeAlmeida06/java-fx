import java.awt.Color;

public class IMC {
    public record Resultado(double imc, String classificacao, Color cor) {}

    public static double lerNumero(String texto) {
        return Double.parseDouble(texto.trim().replace(",", "."));
    }

    public static void validarEntradas(double peso, double altura) {
        if (!Double.isFinite(peso) || !Double.isFinite(altura)
            || peso <= 0 || altura <= 0) {
            throw new IllegalArgumentException(
                "Peso e altura devem ser números maiores que zero."
            );
        }

        if (peso > 1000 || altura > 3) {
            throw new IllegalArgumentException(
                "Confira os valores informados. Use peso em kg e altura em metros."
            );
        }
    }

    public static Resultado calcular(double peso, double altura) {
        validarEntradas(peso, altura);
        double imc = peso / (altura * altura);
        return new Resultado(imc, classificar(imc), corClassificacao(imc));
    }

    public static String classificar(double imc) {
        if (imc < 18.5) return "Abaixo do peso";
        if (imc < 25.0) return "Peso adequado";
        if (imc < 30.0) return "Sobrepeso";
        if (imc < 35.0) return "Obesidade grau I";
        if (imc < 40.0) return "Obesidade grau II";
        return "Obesidade grau III";
    }

    public static Color corClassificacao(double imc) {
        if (imc < 18.5) return Color.decode("#D97706");
        if (imc < 25.0) return Color.decode("#15803D");
        if (imc < 30.0) return Color.decode("#D97706");
        return Color.decode("#B91C1C");
    }
}