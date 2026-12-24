import java.util.Locale;
import java.util.Scanner;

// Calcula o imposto de renda por faixas (progressivo).
// Cada parte do salário paga a alíquota da sua própria faixa.
public class Imposto {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double x = sc.nextDouble();
        double imposto;

        if (x <= 2000.00) {
            System.out.println("Isento");
        } else if (x <= 3000.00) {
            imposto = (x - 2000.00) * 0.08;
            System.out.printf("R$ %.2f%n", imposto);
        } else if (x <= 4500.00) {
            imposto = 80.00 + (x - 3000.00) * 0.18;
            System.out.printf("R$ %.2f%n", imposto);
        } else {
            imposto = 80.00 + 270.00 + (x - 4500.00) * 0.28;
            System.out.printf("R$ %.2f%n", imposto);
        }

        sc.close();
    }
}
