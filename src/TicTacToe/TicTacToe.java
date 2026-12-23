package TicTacToe;

import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter cells: ");
        String cells = scanner.nextLine();

        System.out.println("---------");
        for (int r = 0; r < 3; r++) {
            System.out.println("| " + cells.charAt(r * 3) + " " + cells.charAt(r * 3 + 1) + " " + cells.charAt(r * 3 + 2) + " |");
        }
        System.out.println("---------");
    }
}
