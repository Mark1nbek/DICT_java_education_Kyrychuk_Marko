package CreditCalculator;

import java.util.Locale;
import java.util.Scanner;

public class CreditCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        System.out.println("What do you want to calculate?");
        System.out.println("type \"n\" for number of monthly payments,");
        System.out.println("type \"a\" for annuity monthly payment amount,");
        System.out.println("type \"p\" for loan principal:");
        String mode = scanner.next();

        switch (mode) {
            case "n" -> {
                System.out.println("Enter the loan principal:");
                double principal = scanner.nextDouble();
                System.out.println("Enter the monthly payment:");
                double payment = scanner.nextDouble();
                System.out.println("Enter the loan interest:");
                double i = scanner.nextDouble() / 1200.0;
                int n = (int) Math.ceil(Math.log(payment / (payment - i * principal)) / Math.log(1 + i));
                System.out.println(formatDuration(n));
            }
            case "a" -> {
                System.out.println("Enter the loan principal:");
                double principal = scanner.nextDouble();
                System.out.println("Enter the number of periods:");
                int n = scanner.nextInt();
                System.out.println("Enter the loan interest:");
                double i = scanner.nextDouble() / 1200.0;
                double factor = Math.pow(1 + i, n);
                int payment = (int) Math.ceil(principal * (i * factor) / (factor - 1));
                System.out.println("Your monthly payment = " + payment + "!");
            }
            case "p" -> {
                System.out.println("Enter the annuity payment:");
                double payment = scanner.nextDouble();
                System.out.println("Enter the number of periods:");
                int n = scanner.nextInt();
                System.out.println("Enter the loan interest:");
                double i = scanner.nextDouble() / 1200.0;
                double factor = Math.pow(1 + i, n);
                int principal = (int) Math.floor(payment / ((i * factor) / (factor - 1)));
                System.out.println("Your loan principal = " + principal + "!");
            }
            default -> { }
        }
    }

    static String formatDuration(int totalMonths) {
        int years = totalMonths / 12;
        int months = totalMonths % 12;
        if (years > 0 && months > 0) {
            return "It will take " + years + (years == 1 ? " year" : " years")
                    + " and " + months + (months == 1 ? " month" : " months") + " to repay this loan!";
        }
        if (years > 0) {
            return "It will take " + years + (years == 1 ? " year" : " years") + " to repay this loan!";
        }
        return "It will take " + months + (months == 1 ? " month" : " months") + " to repay this loan!";
    }
}
