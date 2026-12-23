package TicTacToe;

import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter cells: ");
        String cells = scanner.nextLine();
        char[][] grid = new char[3][3];
        for (int i = 0; i < 9; i++) {
            char ch = cells.charAt(i);
            grid[i / 3][i % 3] = ch == '_' ? ' ' : ch;
        }

        printGrid(grid);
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
            if (grid[row - 1][col - 1] != ' ') {
                System.out.println("This cell is occupied! Choose another one!");
                continue;
            }
            grid[row - 1][col - 1] = 'X';
            break;
        }
        printGrid(grid);
    }

    static void printGrid(char[][] grid) {
        System.out.println("---------");
        for (int r = 0; r < 3; r++) {
            System.out.println("| " + grid[r][0] + " " + grid[r][1] + " " + grid[r][2] + " |");
        }
        System.out.println("---------");
    }
}
