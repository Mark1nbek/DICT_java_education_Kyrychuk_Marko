package CoffeeMachine;

import java.util.Scanner;

public class CoffeeMachine {
    private enum State {
        MAIN_MENU,
        BUY_CHOICE,
        FILL_WATER,
        FILL_MILK,
        FILL_BEANS,
        FILL_CUPS,
        OFF
    }

    private enum CoffeeType {
        ESPRESSO(250, 0, 16, 4),
        LATTE(350, 75, 20, 7),
        CAPPUCCINO(200, 100, 12, 6);

        final int water;
        final int milk;
        final int beans;
        final int price;

        CoffeeType(int water, int milk, int beans, int price) {
            this.water = water;
            this.milk = milk;
            this.beans = beans;
            this.price = price;
        }
    }

    private int water;
    private int milk;
    private int beans;
    private int cups;
    private int money;
    private State state;

    public CoffeeMachine(int water, int milk, int beans, int cups, int money) {
        this.water = water;
        this.milk = milk;
        this.beans = beans;
        this.cups = cups;
        this.money = money;
        this.state = State.MAIN_MENU;
        printPrompt();
    }

    public boolean isRunning() {
        return state != State.OFF;
    }

    public void processInput(String rawInput) {
        String input = rawInput.trim();
        switch (state) {
            case MAIN_MENU -> handleMainMenu(input);
            case BUY_CHOICE -> handleBuy(input);
            case FILL_WATER -> {
                water += parseAmount(input);
                state = State.FILL_MILK;
            }
            case FILL_MILK -> {
                milk += parseAmount(input);
                state = State.FILL_BEANS;
            }
            case FILL_BEANS -> {
                beans += parseAmount(input);
                state = State.FILL_CUPS;
            }
            case FILL_CUPS -> {
                cups += parseAmount(input);
                state = State.MAIN_MENU;
            }
            case OFF -> { }
        }
        if (state != State.OFF) {
            printPrompt();
        }
    }

    private void handleMainMenu(String action) {
        switch (action) {
            case "buy" -> state = State.BUY_CHOICE;
            case "fill" -> state = State.FILL_WATER;
            case "take" -> {
                System.out.println("I gave you " + money);
                money = 0;
            }
            case "remaining" -> printRemaining();
            case "exit" -> state = State.OFF;
            default -> System.out.println("Unknown action.");
        }
    }

    private void handleBuy(String choice) {
        switch (choice) {
            case "1" -> brew(CoffeeType.ESPRESSO);
            case "2" -> brew(CoffeeType.LATTE);
            case "3" -> brew(CoffeeType.CAPPUCCINO);
            case "back" -> { }
            default -> System.out.println("Unknown option.");
        }
        state = State.MAIN_MENU;
    }

    private void brew(CoffeeType coffee) {
        if (water < coffee.water) {
            System.out.println("Sorry, not enough water!");
        } else if (milk < coffee.milk) {
            System.out.println("Sorry, not enough milk!");
        } else if (beans < coffee.beans) {
            System.out.println("Sorry, not enough coffee beans!");
        } else if (cups < 1) {
            System.out.println("Sorry, not enough disposable cups!");
        } else {
            System.out.println("I have enough resources, making you a coffee!");
            water -= coffee.water;
            milk -= coffee.milk;
            beans -= coffee.beans;
            cups--;
            money += coffee.price;
        }
    }

    private void printRemaining() {
        System.out.println("The coffee machine has:");
        System.out.println(water + " of water");
        System.out.println(milk + " of milk");
        System.out.println(beans + " of coffee beans");
        System.out.println(cups + " of disposable cups");
        System.out.println(money + " of money");
    }

    private void printPrompt() {
        switch (state) {
            case MAIN_MENU -> System.out.println("Write action (buy, fill, take, remaining, exit):");
            case BUY_CHOICE -> System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:");
            case FILL_WATER -> System.out.println("Write how many ml of water do you want to add:");
            case FILL_MILK -> System.out.println("Write how many ml of milk do you want to add:");
            case FILL_BEANS -> System.out.println("Write how many grams of coffee beans do you want to add:");
            case FILL_CUPS -> System.out.println("Write how many disposable cups of coffee do you want to add:");
            case OFF -> { }
        }
    }

    private int parseAmount(String input) {
        try {
            return Math.max(0, Integer.parseInt(input));
        } catch (NumberFormatException e) {
            System.out.println("Invalid number, adding 0.");
            return 0;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CoffeeMachine machine = new CoffeeMachine(400, 540, 120, 9, 550);
        while (machine.isRunning() && scanner.hasNextLine()) {
            machine.processInput(scanner.nextLine());
        }
    }
}
