import java.util.Scanner;

public class Metodo1 {
    private static final double MONTHLY_RATE = 0.01;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Valor inicial: ");
        double principal = input.nextDouble();
        System.out.print("Quantidade de meses: ");
        int months = input.nextInt();
        if (!Double.isFinite(principal) || principal < 0 || months < 0) {
            System.out.println("Informe um valor nao negativo e uma quantidade de meses nao negativa.");
            return;
        }
        System.out.printf("Saldo estimado: R$ %.2f%n", calculateInvestment(principal, months));
        System.out.println("Estimativa didatica com taxa fixa de 1%% ao mes; nao representa uma oferta financeira.");
    }

    public static double calculateInvestment(double principal, int months) {
        return principal * Math.pow(1 + MONTHLY_RATE, months);
    }
}