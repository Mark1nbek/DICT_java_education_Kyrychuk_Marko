package Hangman;

import java.util.Random;
import java.util.Scanner;

public class Hangman {
    public static void main(String[] args) {
        String[] words = {"python", "java", "javascript", "kotlin"};
        String secret = words[new Random().nextInt(words.length)];
        String hint = secret.substring(0, 2) + "-".repeat(secret.length() - 2);
        Scanner scanner = new Scanner(System.in);

        System.out.println("HANGMAN");
        System.out.print("Guess the word " + hint + ": ");
        String guess = scanner.nextLine();

        if (guess.equals(secret)) {
            System.out.println("You survived!");
        } else {
            System.out.println("You lost!");
        }
    }
}
