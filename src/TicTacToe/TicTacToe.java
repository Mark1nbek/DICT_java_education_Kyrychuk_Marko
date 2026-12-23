package TicTacToe;

import java.util.Scanner;

public class TicTacToe {
    private static class Board {
        private final char[][] cells = new char[3][3];

        Board() {
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    cells[r][c] = ' ';
                }
            }
        }

        boolean isFree(int row, int col) {
            return cells[row][col] == ' ';
        }

        void place(int row, int col, char mark) {
            cells[row][col] = mark;
        }

        boolean hasWinner(char mark) {
            for (int i = 0; i < 3; i++) {
                if (cells[i][0] == mark && cells[i][1] == mark && cells[i][2] == mark) {
                    return true;
                }
                if (cells[0][i] == mark && cells[1][i] == mark && cells[2][i] == mark) {
                    return true;
                }
            }
            return (cells[0][0] == mark && cells[1][1] == mark && cells[2][2] == mark)
                    || (cells[0][2] == mark && cells[1][1] == mark && cells[2][0] == mark);
        }

        boolean isFull() {
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    if (cells[r][c] == ' ') {
                        return false;
                    }
                }
            }
            return true;
        }

        void print() {
            System.out.println("---------");
            for (int r = 0; r < 3; r++) {
                System.out.println("| " + cells[r][0] + " " + cells[r][1] + " " + cells[r][2] + " |");
            }
            System.out.println("---------");
        }
    }

    private final Board board = new Board();
    private char currentPlayer = 'X';

    public void run(Scanner scanner) {
        board.print();
        while (true) {
            int[] move = readMove(scanner);
            board.place(move[0], move[1], currentPlayer);
            board.print();

            if (board.hasWinner(currentPlayer)) {
                System.out.println(currentPlayer + " wins");
                break;
            }
            if (board.isFull()) {
                System.out.println("Draw");
                break;
            }
            currentPlayer = currentPlayer == 'X' ? 'O' : 'X';
        }
    }

    private int[] readMove(Scanner scanner) {
        while (true) {
            System.out.print("Enter the coordinates: ");
            String[] parts = scanner.nextLine().trim().split("\\s+");
            if (parts.length != 2) {
                System.out.println("You should enter numbers!");
                continue;
            }
            int row;
            int col;
            try {
                row = Integer.parseInt(parts[0]);
                col = Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                System.out.println("You should enter numbers!");
                continue;
            }
            if (row < 1 || row > 3 || col < 1 || col > 3) {
                System.out.println("Coordinates should be from 1 to 3!");
                continue;
            }
            if (!board.isFree(row - 1, col - 1)) {
                System.out.println("This cell is occupied! Choose another one!");
                continue;
            }
            return new int[]{row - 1, col - 1};
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        new TicTacToe().run(scanner);
    }
}
