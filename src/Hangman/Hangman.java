package Hangman;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Hangman {
    public static void main(String[] args) {
        String[] words = {"python", "java", "javascript", "kotlin"};
        String secret = words[new Random().nextInt(words.length)];
        char[] hidden = new char[secret.length()];
        Arrays.fill(hidden, '-');
        Scanner scanner = new Scanner(System.in);
        int lives = 8;

        System.out.println("HANGMAN");
        while (lives > 0) {
            System.out.println();
            System.out.println(new String(hidden));
            System.out.print("Input a letter: ");
            String input = scanner.nextLine();
            if (input.isEmpty()) {
                continue;
            }
            char letter = input.charAt(0);
            boolean inWord = secret.indexOf(letter) >= 0;
            boolean opened = false;
            for (int i = 0; i < secret.length(); i++) {
                if (secret.charAt(i) == letter && hidden[i] == '-') {
                    hidden[i] = letter;
                    opened = true;
                }
            }
            if (!inWord) {
                System.out.println("That letter doesn't appear in the word");
                lives--;
            } else if (!opened) {
                System.out.println("No improvements");
                lives--;
            }
            if (new String(hidden).equals(secret)) {
                System.out.println();
                System.out.println(secret);
                System.out.println("You guessed the word!");
                System.out.println("You survived!");
                return;
            }
        }

        System.out.println("You lost!");
    }
}
