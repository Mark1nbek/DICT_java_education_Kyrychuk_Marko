package Hangman;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class Hangman {
    private static final String[] WORDS = {"python", "java", "javascript", "kotlin"};
    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("HANGMAN");

        while (true) {
            System.out.print("Type \"play\" to play the game, \"exit\" to quit: ");
            String cmd = scanner.nextLine().trim();
            if (cmd.equals("play")) {
                playRound(scanner);
            } else if (cmd.equals("exit")) {
                break;
            }
        }
    }

    private static void playRound(Scanner scanner) {
        String secret = WORDS[RANDOM.nextInt(WORDS.length)];
        char[] hidden = new char[secret.length()];
        Arrays.fill(hidden, '-');
        Set<Character> tried = new HashSet<>();
        int lives = 8;

        while (lives > 0) {
            System.out.println();
            System.out.println(new String(hidden));
            System.out.print("Input a letter: ");
            String input = scanner.nextLine();

            if (input.length() != 1) {
                System.out.println("You should input a single letter");
                continue;
            }
            char letter = input.charAt(0);
            if (letter < 'a' || letter > 'z') {
                System.out.println("Please enter a lowercase English letter");
                continue;
            }
            if (!tried.add(letter)) {
                System.out.println("You've already guessed this letter");
                continue;
            }

            boolean found = false;
            for (int i = 0; i < secret.length(); i++) {
                if (secret.charAt(i) == letter) {
                    hidden[i] = letter;
                    found = true;
                }
            }
            if (!found) {
                System.out.println("That letter doesn't appear in the word");
                lives--;
            }
            if (new String(hidden).equals(secret)) {
                System.out.println("You guessed the word " + secret + "!");
                System.out.println("You survived!");
                return;
            }
        }

        System.out.println("You lost!");
    }
}
