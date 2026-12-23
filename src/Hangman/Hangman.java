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

        System.out.println("HANGMAN");
        for (int tries = 0; tries < 8; tries++) {
            System.out.println();
            System.out.println(new String(hidden));
            System.out.print("Input a letter: ");
            String input = scanner.nextLine();
            if (input.isEmpty()) {
                continue;
            }
            char letter = input.charAt(0);
            boolean found = false;
            for (int i = 0; i < secret.length(); i++) {
                if (secret.charAt(i) == letter) {
                    hidden[i] = letter;
                    found = true;
                }
            }
            if (!found) {
                System.out.println("That letter doesn't appear in the word");
            }
        }

        System.out.println();
        System.out.println("Thanks for playing!");
        System.out.println("We'll see how well you did in the next stage");
    }
}
