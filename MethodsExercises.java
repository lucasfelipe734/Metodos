import java.math.BigInteger;
import java.util.Scanner;

/** Console exercises for methods, loops, and integer arithmetic. */
public final class MethodsExercises {
    private static final Scanner INPUT = new Scanner(System.in);

    private MethodsExercises() { }

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n1 - Fatorial\n2 - Tabuada\n3 - Aposentadoria (exemplo)\n4 - Potência inteira\n5 - Sair");
            int option = readInt("Escolha uma opção: ", 1, 5);
            switch (option) {
                case 1 -> factorialExercise();
                case 2 -> multiplicationTableExercise();
                case 3 -> retirementExercise();
                case 4 -> powerExercise();
                case 5 -> running = false;
                default -> throw new IllegalStateException("Opção validada fora do intervalo.");
            }
        }
    }

    static BigInteger factorial(int value) {
        if (value < 0 || value > 10_000) {
            throw new IllegalArgumentException("Use um inteiro entre 0 e 10000.");
        }
        BigInteger result = BigInteger.ONE;
        for (int factor = 2; factor <= value; factor++) {
            result = result.multiply(BigInteger.valueOf(factor));
        }
        return result;
    }

    static BigInteger power(BigInteger base, int exponent) {
        if (exponent < 0 || exponent > 1_000) {
            throw new IllegalArgumentException("Use um expoente entre 0 e 1000.");
        }
        return base.pow(exponent);
    }

    static int yearsUntilReferenceAge(int currentAge, int referenceAge) {
        if (currentAge < 0 || currentAge > 120 || (referenceAge != 60 && referenceAge != 65)) {
            throw new IllegalArgumentException("Idade ou referência inválida para este exercício.");
        }
        return Math.max(0, referenceAge - currentAge);
    }

    private static void factorialExercise() {
        int value = readInt("Digite um inteiro entre 0 e 10000: ", 0, 10_000);
        System.out.println(value + "! = " + factorial(value));
    }

    private static void multiplicationTableExercise() {
        BigInteger value = readBigInteger("Digite um inteiro: ");
        for (int multiplier = 0; multiplier <= 10; multiplier++) {
            System.out.printf("%s x %d = %s%n", value, multiplier, value.multiply(BigInteger.valueOf(multiplier)));
        }
    }

    private static void retirementExercise() {
        int age = readInt("Idade atual (0 a 120): ", 0, 120);
        int referenceAge;
        do {
            referenceAge = readInt("Idade de referência didática (60 ou 65): ", 60, 65);
            if (referenceAge != 60 && referenceAge != 65) System.out.println("Escolha 60 ou 65 para este exemplo.");
        } while (referenceAge != 60 && referenceAge != 65);
        System.out.printf("Faltam %d anos pela referência escolhida.%n", yearsUntilReferenceAge(age, referenceAge));
        System.out.println("Exercício simplificado; não representa regras legais de aposentadoria.");
    }

    private static void powerExercise() {
        BigInteger base = readBigInteger("Base inteira: ");
        int exponent = readInt("Expoente não negativo (0 a 1000): ", 0, 1_000);
        System.out.println("Resultado: " + power(base, exponent));
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(INPUT.nextLine().trim());
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) {
                // A mensagem abaixo orienta a nova tentativa.
            }
            System.out.printf("Informe um número inteiro entre %d e %d.%n", min, max);
        }
    }

    private static BigInteger readBigInteger(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return new BigInteger(INPUT.nextLine().trim());
            } catch (NumberFormatException ignored) {
                System.out.println("Informe um número inteiro válido.");
            }
        }
    }
}

