package MatrixProcessing;

import java.util.Scanner;

public class MatrixProcessing {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int r1 = scanner.nextInt();
        int c1 = scanner.nextInt();
        int[][] a = readMatrix(scanner, r1, c1);
        int r2 = scanner.nextInt();
        int c2 = scanner.nextInt();
        int[][] b = readMatrix(scanner, r2, c2);

        if (r1 != r2 || c1 != c2) {
            System.out.println("ERROR");
            return;
        }
        for (int i = 0; i < r1; i++) {
            StringBuilder line = new StringBuilder();
            for (int j = 0; j < c1; j++) {
                if (j > 0) line.append(" ");
                line.append(a[i][j] + b[i][j]);
            }
            System.out.println(line);
        }
    }

    static int[][] readMatrix(Scanner scanner, int rows, int cols) {
        int[][] m = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                m[i][j] = scanner.nextInt();
            }
        }
        return m;
    }
}
