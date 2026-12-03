import java.util.Scanner;

public class tamagotchi1 {

    static Scanner input = new Scanner(System.in);

    static int energy = 60;
    static int happiness = 60;
    static int satiety = 60;

    static String[] foods = { "Lettuce", "Fish", "Cake" };
    static int[] foodPoints = { 10, 20, 35 };

    public static void main(String[] args) {
        System.out.println("Welcome to Tamagotchi!");
        System.out.print("Name your pet: ");
        String petName = input.nextLine();

        int type = 0;
        while (type < 1 || type > 3) {
            System.out.println("Choose your pet:");
            System.out.println("1. Dragon");
            System.out.println("2. Dog");
            System.out.println("3. Shark");
            System.out.print("Option: ");
            type = readNumber();
            if (type < 1 || type > 3) {
                System.out.println("Invalid option.");
            }
        }

        String petType;
        if (type == 1) {
            petType = "Dragon";
        } else if (type == 2) {
            petType = "Dog";
        } else {
            petType = "Shark";
        }

        showInfo(petName, petType);

        int turn = 1;
        boolean quit = false;
        boolean dead = false;

        while (turn <= 10 && !quit && !dead) {
            System.out.println("Turn " + turn + "/10");
            showMenu();
            int option = readNumber();
            boolean usedTurn = false;

            if (option == 1) {
                showFoods();
                int food = readNumber();
                if (food >= 1 && food <= foods.length) {
                    doAction(0, 5, foodPoints[food - 1]);
                    System.out.println(petName + " ate " + foods[food - 1] + ".");
                    usedTurn = true;
                } else {
                    System.out.println("That food does not exist.");
                }
            } else if (option == 2) {
                doAction(-15, 20, -10);
                System.out.println(petName + " played a lot!");
                usedTurn = true;
            } else if (option == 3) {
                doAction(25, -5, -10);
                System.out.println(petName + " slept.");
                showStatus(petName, energy);
                usedTurn = true;
            } else if (option == 4) {
                showStatus(petName, energy, happiness, satiety);
            } else if (option == 0) {
                quit = true;
            } else {
                System.out.println("Invalid option, try again.");
            }

            if (usedTurn) {
                happiness = limit(happiness - 5);
                turn++;
                if (energy == 0 || happiness == 0 || satiety == 0) {
                    dead = true;
                }
            }
        }

        if (dead) {
            showStatus(petName, energy, happiness, satiety);
            System.out.println(petName + " died. You lose.");
        } else if (quit) {
            System.out.println("You left the game. Bye!");
        } else {
            System.out.println(petName + " survived 10 turns. You win!");
        }
    }

    static void showMenu() {
        System.out.println();
        System.out.println("Tamagotchi:");
        System.out.println();
        System.out.println("1. Feed");
        System.out.println("2. Play");
        System.out.println("3. Sleep");
        System.out.println("4. General status");
        System.out.println("0. Exit");
        System.out.println();
        System.out.print("Choose an option: ");
    }

    static void showFoods() {
        System.out.println("Food menu:");
        for (int i = 0; i < foods.length; i++) {
            System.out.println((i + 1) + ". " + foods[i] + " (+" + foodPoints[i] + ")");
        }
        System.out.print("Choose a food: ");
    }

    static void doAction(int e, int h, int s) {
        energy = limit(energy + e);
        happiness = limit(happiness + h);
        satiety = limit(satiety + s);
    }

    static int limit(int value) {
        if (value > 100) {
            return 100;
        }
        if (value < 0) {
            return 0;
        }
        return value;
    }

    static void showInfo(String petName, String petType) {
        System.out.println("Your pet is ready!");
        System.out.println("Name: " + petName);
        System.out.println("Type: " + petType);
        System.out.println("Energy: " + energy);
        System.out.println("Happiness: " + happiness);
        System.out.println("Satiety: " + satiety);
    }

    static void showStatus(String petName, int energy) {
        System.out.println(petName + " energy: " + energy);
    }

    static void showStatus(String petName, int energy, int happiness, int satiety) {
        System.out.println("Status of " + petName);
        System.out.println("Energy: " + energy);
        System.out.println("Happiness: " + happiness);
        System.out.println("Satiety: " + satiety);
    }

    static int readNumber() {
        if (input.hasNextInt()) {
            int n = input.nextInt();
            input.nextLine();
            return n;
        }
        input.nextLine();
        return -1;
    }
}