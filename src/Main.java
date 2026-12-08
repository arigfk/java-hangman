import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean play = true;
        WordProvider wordProvider = new WordProvider();
        System.out.println("----- HANGMAN -----\n");
        int choice;
        while(play) {
            System.out.println("1. Start game");
            System.out.println("2. Exit");
            System.out.print("\nChoose an option: ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                System.out.println("Invalid input. Enter a number!");
                scanner.next();
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.println("Game started. Good luck!");
                    String correctWord = wordProvider.getRandomWord();
                    System.out.println(correctWord);
                }

                case 2 -> {
                    System.out.println("Goodbye!");
                    play = false;
                }

                default -> {
                    System.out.println("Invalid option!\n");
                }
            }
        }
        scanner.close();
    }
}
