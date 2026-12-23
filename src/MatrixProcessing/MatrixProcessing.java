package MatrixProcessing;

import java.util.Locale;
import java.util.Scanner;

public class MatrixProcessing {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        while (true) {
            System.out.println("1. Add matrices");
            System.out.println("2. Multiply matrix by a constant");
            System.out.println("3. Multiply matrices");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");
            int choice = scanner.nextInt();
            if (choice == 0) {
                break;
            }
            if (choice == 1) {
                double[][] a = readMatrix(scanner, "first ");
                double[][] b = readMatrix(scanner, "second ");
                if (a.length != b.length || a[0].length != b[0].length) {
                    System.out.println("The operation cannot be performed.");
                    continue;
                }
                double[][] res = new double[a.length][a[0].length];
                for (int i = 0; i < a.length; i++) {
                    for (int j = 0; j < a[0].length; j++) {
                        res[i][j] = a[i][j] + b[i][j];
                    }
                }
                printResult(res);
            } else if (choice == 2) {
                double[][] a = readMatrix(scanner, "");
                System.out.print("Enter constant: ");
                double k = scanner.nextDouble();
                double[][] res = new double[a.length][a[0].length];
                for (int i = 0; i < a.length; i++) {
                    for (int j = 0; j < a[0].length; j++) {
                        res[i][j] = a[i][j] * k;
                    }
                }
                printResult(res);
            } else if (choice == 3) {
                double[][] a = readMatrix(scanner, "first ");
                double[][] b = readMatrix(scanner, "second ");
                if (a[0].length != b.length) {
                    System.out.println("The operation cannot be performed.");
                    continue;
                }
                double[][] res = new double[a.length][b[0].length];
                for (int i = 0; i < a.length; i++) {
                    for (int j = 0; j < b[0].length; j++) {
                        for (int t = 0; t < a[0].length; t++) {
                            res[i][j] += a[i][t] * b[t][j];
                        }
                    }
                }
                printResult(res);
            }
        }
    }

    static double[][] readMatrix(Scanner scanner, String label) {
        System.out.print("Enter size of " + label + "matrix: ");
        int rows = scanner.nextInt();
        int cols = scanner.nextInt();
        System.out.println("Enter " + label + "matrix:");
        double[][] m = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                m[i][j] = scanner.nextDouble();
            }
        }
        return m;
    }

    static void printResult(double[][] m) {
        System.out.println("The result is:");
        for (double[] row : m) {
            StringBuilder line = new StringBuilder();
            for (int j = 0; j < row.length; j++) {
                if (j > 0) line.append(" ");
                double v = row[j];
                if (v == Math.rint(v)) {
                    line.append((long) v);
                } else {
                    line.append(v);
                }
            }
            System.out.println(line);
        }
    }
}
