import java.math.BigInteger;

public final class MethodsExercisesTest {
    public static void main(String[] args) {
        check(MethodsExercises.factorial(0).equals(BigInteger.ONE), "0! = 1");
        check(MethodsExercises.factorial(5).equals(BigInteger.valueOf(120)), "5! = 120");
        check(MethodsExercises.power(BigInteger.valueOf(-2), 3).equals(BigInteger.valueOf(-8)), "negative base power");
        check(MethodsExercises.power(BigInteger.TEN, 0).equals(BigInteger.ONE), "power zero");
        check(MethodsExercises.yearsUntilReferenceAge(65, 60) == 0, "reference age already reached");
        check(MethodsExercises.yearsUntilReferenceAge(40, 65) == 25, "years to reference age");
        check(Metodo1.parseAmount("1.234,56").toPlainString().equals("1234.56"), "Brazilian amount parsing");
        check(Metodo1.calculateInvestment(Metodo1.parseAmount("100,00"), 1).toPlainString().equals("101.00"), "one-month estimate");
        expectInvalid(() -> MethodsExercises.factorial(-1));
        expectInvalid(() -> MethodsExercises.power(BigInteger.TWO, 1_001));
        expectInvalid(() -> Metodo1.parseAmount("abc"));
        System.out.println("All methods exercise checks passed.");
    }

    private static void check(boolean condition, String label) {
        if (!condition) throw new AssertionError(label);
    }

    private static void expectInvalid(Runnable operation) {
        try {
            operation.run();
            throw new AssertionError("Expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // Expected validation behavior.
        }
    }
}

