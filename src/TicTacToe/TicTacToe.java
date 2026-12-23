package TicTacToe;

import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter cells: ");
        String cells = scanner.nextLine();
        char[][] grid = new char[3][3];
        for (int i = 0; i < 9; i++) {
            grid[i / 3][i % 3] = cells.charAt(i);
        }

        printGrid(grid);
        System.out.println(analyze(grid));
    }

    static void printGrid(char[][] grid) {
        System.out.println("---------");
        for (int r = 0; r < 3; r++) {
            System.out.println("| " + grid[r][0] + " " + grid[r][1] + " " + grid[r][2] + " |");
        }
        System.out.println("---------");
    }

    static String analyze(char[][] g) {
        int xCount = 0;
        int oCount = 0;
        boolean hasEmpty = false;
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (g[r][c] == 'X') xCount++;
                else if (g[r][c] == 'O') oCount++;
                else hasEmpty = true;
            }
        }
        boolean xWin = hasWinner(g, 'X');
        boolean oWin = hasWinner(g, 'O');
        if ((xWin && oWin) || Math.abs(xCount - oCount) >= 2) {
            return "Impossible";
        }
        if (xWin) return "X wins";
        if (oWin) return "O wins";
        return hasEmpty ? "Game not finished" : "Draw";
    }

    static boolean hasWinner(char[][] g, char p) {
        for (int i = 0; i < 3; i++) {
            if (g[i][0] == p && g[i][1] == p && g[i][2] == p) return true;
            if (g[0][i] == p && g[1][i] == p && g[2][i] == p) return true;
        }
        return (g[0][0] == p && g[1][1] == p && g[2][2] == p)
                || (g[0][2] == p && g[1][1] == p && g[2][0] == p);
    }
}
