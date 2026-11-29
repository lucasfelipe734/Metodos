import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

/** Compound-interest exercise with a fixed, illustrative rate. */
public final class Metodo1 {
    private static final BigDecimal MONTHLY_FACTOR = new BigDecimal("1.01");
    private static final Scanner INPUT = new Scanner(System.in);

    private Metodo1() { }

    public static void main(String[] args) {
        BigDecimal principal = readPrincipal();
        int months = readMonths();
        System.out.println("Saldo estimado: R$ " + calculateInvestment(principal, months).toPlainString());
        System.out.println("Estimativa didática com taxa fixa hipotética de 1% ao mês; não é oferta financeira.");
    }

    static BigDecimal calculateInvestment(BigDecimal principal, int months) {
        if (principal.signum() < 0 || months < 0 || months > 1_200) {
            throw new IllegalArgumentException("Valor ou prazo fora do intervalo permitido.");
        }
        return principal.multiply(MONTHLY_FACTOR.pow(months)).setScale(2, RoundingMode.HALF_UP);
    }

    static BigDecimal parseAmount(String raw) {
        String value = raw.trim();
        if (value.matches("(?:\\d{1,3}(?:\\.\\d{3})+|\\d+)(?:,\\d{1,2})?")) {
            value = value.replace(".", "").replace(',', '.');
        } else if (!value.matches("\\d+(?:\\.\\d{1,2})?")) {
            throw new IllegalArgumentException("Use um valor como 1250,50 ou 1.250,50.");
        }
        return new BigDecimal(value).setScale(2, RoundingMode.HALF_UP);
    }

    private static BigDecimal readPrincipal() {
        while (true) {
            System.out.print("Valor inicial (R$): ");
            try {
                BigDecimal value = parseAmount(INPUT.nextLine());
                if (value.signum() >= 0) return value;
            } catch (IllegalArgumentException exception) {
                System.out.println("Valor inválido. Use um número não negativo com até duas casas decimais.");
                continue;
            }
            System.out.println("O valor não pode ser negativo.");
        }
    }

    private static int readMonths() {
        while (true) {
            System.out.print("Quantidade de meses (0 a 1200): ");
            try {
                int months = Integer.parseInt(INPUT.nextLine().trim());
                if (months >= 0 && months <= 1_200) return months;
            } catch (NumberFormatException ignored) {
                // A mensagem abaixo orienta a nova tentativa.
            }
            System.out.println("Informe um número inteiro entre 0 e 1200.");
        }
    }
}

