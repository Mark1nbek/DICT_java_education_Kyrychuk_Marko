package MatrixProcessing;

import java.util.Locale;
import java.util.Scanner;

public class MatrixProcessing {
    private static class Matrix {
        private final double[][] data;
        private final int rows;
        private final int cols;

        Matrix(double[][] data) {
            this.data = data;
            this.rows = data.length;
            this.cols = data[0].length;
        }

        Matrix add(Matrix other) {
            if (rows != other.rows || cols != other.cols) {
                return null;
            }
            double[][] res = new double[rows][cols];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    res[i][j] = data[i][j] + other.data[i][j];
                }
            }
            return new Matrix(res);
        }

        Matrix scale(double k) {
            double[][] res = new double[rows][cols];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    res[i][j] = data[i][j] * k;
                }
            }
            return new Matrix(res);
        }

        Matrix multiply(Matrix other) {
            if (cols != other.rows) {
                return null;
            }
            double[][] res = new double[rows][other.cols];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < other.cols; j++) {
                    for (int t = 0; t < cols; t++) {
                        res[i][j] += data[i][t] * other.data[t][j];
                    }
                }
            }
            return new Matrix(res);
        }

        Matrix transpose(int mode) {
            if (mode == 1) {
                double[][] res = new double[cols][rows];
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        res[j][i] = data[i][j];
                    }
                }
                return new Matrix(res);
            }
            if (mode == 2) {
                double[][] res = new double[cols][rows];
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        res[cols - 1 - j][rows - 1 - i] = data[i][j];
                    }
                }
                return new Matrix(res);
            }
            if (mode == 3) {
                double[][] res = new double[rows][cols];
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        res[i][cols - 1 - j] = data[i][j];
                    }
                }
                return new Matrix(res);
            }
            double[][] res = new double[rows][cols];
            for (int i = 0; i < rows; i++) {
                System.arraycopy(data[rows - 1 - i], 0, res[i], 0, cols);
            }
            return new Matrix(res);
        }

        Matrix minor(int skipRow, int skipCol) {
            double[][] res = new double[rows - 1][cols - 1];
            int r = 0;
            for (int i = 0; i < rows; i++) {
                if (i == skipRow) continue;
                int c = 0;
                for (int j = 0; j < cols; j++) {
                    if (j == skipCol) continue;
                    res[r][c++] = data[i][j];
                }
                r++;
            }
            return new Matrix(res);
        }

        Double determinant() {
            if (rows != cols) {
                return null;
            }
            if (rows == 1) {
                return data[0][0];
            }
            if (rows == 2) {
                return data[0][0] * data[1][1] - data[0][1] * data[1][0];
            }
            double det = 0;
            for (int j = 0; j < cols; j++) {
                double sign = (j % 2 == 0) ? 1.0 : -1.0;
                det += sign * data[0][j] * minor(0, j).determinant();
            }
            return det;
        }

        Matrix inverse() {
            Double det = determinant();
            if (det == null || Math.abs(det) < 1e-12) {
                return null;
            }
            if (rows == 1) {
                return new Matrix(new double[][]{{1.0 / det}});
            }
            double[][] cofactors = new double[rows][cols];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    double sign = ((i + j) % 2 == 0) ? 1.0 : -1.0;
                    cofactors[i][j] = sign * minor(i, j).determinant();
                }
            }
            return new Matrix(cofactors).transpose(1).scale(1.0 / det);
        }

        void print(boolean roundTwo) {
            System.out.println("The result is:");
            for (double[] row : data) {
                StringBuilder line = new StringBuilder();
                for (int j = 0; j < row.length; j++) {
                    if (j > 0) line.append(" ");
                    line.append(formatValue(row[j], roundTwo));
                }
                System.out.println(line);
            }
        }

        private String formatValue(double raw, boolean roundTwo) {
            double v = Math.abs(raw) < 1e-12 ? 0.0 : raw;
            if (Math.abs(v - Math.rint(v)) < 1e-9) {
                return String.valueOf(Math.round(v));
            }
            if (!roundTwo) {
                return String.valueOf(v);
            }
            double rounded = Math.round(v * 100.0) / 100.0;
            if (Math.abs(rounded) < 1e-12) {
                return "0";
            }
            if (Math.abs(rounded - Math.rint(rounded)) < 1e-9) {
                return String.valueOf(Math.round(rounded));
            }
            return String.format(Locale.US, "%.2f", rounded);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        while (true) {
            System.out.println("1. Add matrices");
            System.out.println("2. Multiply matrix by a constant");
            System.out.println("3. Multiply matrices");
            System.out.println("4. Transpose matrix");
            System.out.println("5. Calculate a determinant");
            System.out.println("6. Inverse matrix");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");
            int choice = scanner.nextInt();
            if (choice == 0) {
                break;
            }
            switch (choice) {
                case 1 -> {
                    Matrix a = readMatrix(scanner, "size of first matrix", "first matrix");
                    Matrix b = readMatrix(scanner, "size of second matrix", "second matrix");
                    Matrix res = a.add(b);
                    if (res == null) System.out.println("The operation cannot be performed.");
                    else res.print(false);
                }
                case 2 -> {
                    Matrix a = readMatrix(scanner, "size of matrix", "matrix");
                    System.out.print("Enter constant: ");
                    a.scale(scanner.nextDouble()).print(false);
                }
                case 3 -> {
                    Matrix a = readMatrix(scanner, "size of first matrix", "first matrix");
                    Matrix b = readMatrix(scanner, "size of second matrix", "second matrix");
                    Matrix res = a.multiply(b);
                    if (res == null) System.out.println("The operation cannot be performed.");
                    else res.print(false);
                }
                case 4 -> {
                    System.out.println("1. Main diagonal");
                    System.out.println("2. Side diagonal");
                    System.out.println("3. Vertical line");
                    System.out.println("4. Horizontal line");
                    System.out.print("Your choice: ");
                    int mode = scanner.nextInt();
                    Matrix a = readMatrix(scanner, "matrix size", "matrix");
                    a.transpose(mode).print(false);
                }
                case 5 -> {
                    Matrix a = readMatrix(scanner, "matrix size", "matrix");
                    Double det = a.determinant();
                    if (det == null) System.out.println("The operation cannot be performed.");
                    else {
                        System.out.println("The result is:");
                        if (Math.abs(det - Math.rint(det)) < 1e-9) System.out.println(Math.round(det));
                        else System.out.println(det);
                    }
                }
                case 6 -> {
                    Matrix a = readMatrix(scanner, "matrix size", "matrix");
                    Matrix inv = a.inverse();
                    if (inv == null) System.out.println("This matrix doesn't have an inverse.");
                    else inv.print(true);
                }
                default -> { }
            }
        }
    }

    private static Matrix readMatrix(Scanner scanner, String sizePrompt, String matrixPrompt) {
        System.out.print("Enter " + sizePrompt + ": ");
        int rows = scanner.nextInt();
        int cols = scanner.nextInt();
        System.out.println("Enter " + matrixPrompt + ":");
        double[][] data = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i][j] = scanner.nextDouble();
            }
        }
        return new Matrix(data);
    }
}
