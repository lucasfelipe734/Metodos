import java.math.BigInteger;
import java.util.Scanner;

public class ex1 {
    private static final Scanner INPUT = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1 - Fatorial\n2 - Tabuada\n3 - Aposentadoria (exemplo)\n4 - Potencia inteira\n5 - Sair");
            System.out.print("Escolha uma opcao: ");
            int choice = INPUT.nextInt();
            switch (choice) {
                case 1: factorial(); break;
                case 2: multiplicationTable(); break;
                case 3: retirementEstimate(); break;
                case 4: power(); break;
                case 5: return;
                default: System.out.println("Opcao invalida.");
            }
        }
    }

    private static void factorial() {
        System.out.print("Digite um inteiro entre 0 e 10000: ");
        int value = INPUT.nextInt();
        if (value < 0 || value > 10000) {
            System.out.println("O fatorial exige um inteiro entre 0 e 10000.");
            return;
        }
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= value; i++) result = result.multiply(BigInteger.valueOf(i));
        System.out.println(value + "! = " + result);
    }

    private static void multiplicationTable() {
        System.out.print("Digite um inteiro: ");
        int value = INPUT.nextInt();
        for (int i = 0; i <= 10; i++) System.out.printf("%d x %d = %d%n", value, i, value * i);
    }

    private static void retirementEstimate() {
        System.out.print("Idade atual: ");
        int age = INPUT.nextInt();
        if (age < 0 || age > 120) {
            System.out.println("Idade invalida.");
            return;
        }
        System.out.print("Idade de referencia para este exemplo (60 ou 65): ");
        int retirementAge = INPUT.nextInt();
        if (retirementAge != 60 && retirementAge != 65) {
            System.out.println("Escolha 60 ou 65 para o exemplo.");
            return;
        }
        System.out.printf("Faltam %d anos pela referencia escolhida.%n", Math.max(0, retirementAge - age));
        System.out.println("Este calculo e apenas um exercicio; regras reais dependem do caso e da legislacao vigente.");
    }

    private static void power() {
        System.out.print("Base inteira: ");
        int base = INPUT.nextInt();
        System.out.print("Expoente inteiro nao negativo: ");
        int exponent = INPUT.nextInt();
        if (exponent < 0 || exponent > 1000) {
            System.out.println("Use um expoente entre 0 e 1000.");
            return;
        }
        System.out.println("Resultado: " + BigInteger.valueOf(base).pow(exponent));
    }
}
