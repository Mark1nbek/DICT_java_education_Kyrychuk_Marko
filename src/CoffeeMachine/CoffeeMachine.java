package CoffeeMachine;

import java.util.Scanner;

public class CoffeeMachine {
    static int water = 400;
    static int milk = 540;
    static int beans = 120;
    static int cups = 9;
    static int money = 550;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Write action (buy, fill, take, remaining, exit):");
            String action = scanner.next();
            if (action.equals("exit")) {
                break;
            }
            switch (action) {
                case "buy" -> buy(scanner);
                case "fill" -> fill(scanner);
                case "take" -> take();
                case "remaining" -> printState();
                default -> { }
            }
        }
    }

    static void printState() {
        System.out.println("The coffee machine has:");
        System.out.println(water + " of water");
        System.out.println(milk + " of milk");
        System.out.println(beans + " of coffee beans");
        System.out.println(cups + " of disposable cups");
        System.out.println(money + " of money");
    }

    static void buy(Scanner scanner) {
        System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:");
        String choice = scanner.next();
        switch (choice) {
            case "1" -> makeCoffee(250, 0, 16, 4);
            case "2" -> makeCoffee(350, 75, 20, 7);
            case "3" -> makeCoffee(200, 100, 12, 6);
            case "back" -> { }
            default -> { }
        }
    }

    static void makeCoffee(int reqWater, int reqMilk, int reqBeans, int price) {
        if (water < reqWater) {
            System.out.println("Sorry, not enough water!");
        } else if (milk < reqMilk) {
            System.out.println("Sorry, not enough milk!");
        } else if (beans < reqBeans) {
            System.out.println("Sorry, not enough coffee beans!");
        } else if (cups < 1) {
            System.out.println("Sorry, not enough disposable cups!");
        } else {
            System.out.println("I have enough resources, making you a coffee!");
            water -= reqWater;
            milk -= reqMilk;
            beans -= reqBeans;
            cups--;
            money += price;
        }
    }

    static void fill(Scanner scanner) {
        System.out.println("Write how many ml of water do you want to add:");
        water += scanner.nextInt();
        System.out.println("Write how many ml of milk do you want to add:");
        milk += scanner.nextInt();
        System.out.println("Write how many grams of coffee beans do you want to add:");
        beans += scanner.nextInt();
        System.out.println("Write how many disposable cups of coffee do you want to add:");
        cups += scanner.nextInt();
    }

    static void take() {
        System.out.println("I gave you " + money);
        money = 0;
    }
}
