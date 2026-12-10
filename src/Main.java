import java.io.IOException;
import java.util.Scanner;

public class Main {

    private static void startGame(WordProvider wordProvider, Scanner scanner) {
        String correctWord = wordProvider.getRandomWord();
        System.out.println("Game started. Good luck!");
        GameRound round = new GameRound(correctWord);
        while (!round.isWon() && !round.isLost()) {
            System.out.println();
            DrawHangman.draw(round.getMistakes());
            System.out.println("Word: " + round.getMaskedWord());
            System.out.println("Mistakes: " + round.getMistakes() + "/" + round.getMaxMistakes());
            System.out.println("Used letters: " + round.getUsedLetters());
            System.out.print("Enter a letter: ");
            String input = scanner.next();
            char letter = Character.toLowerCase(input.charAt(0));
            if (input.length() != 1  || letter < 'a' || letter > 'z') {
                System.out.println("Invalid input! Enter one letter from a to z");
                continue;
            }
            switch (round.guessLetter(letter)) {
                case CORRECT -> System.out.println("\nGood job!");

                case INCORRECT ->  System.out.println("\nTry again!");

                case ALREADY_USED -> System.out.println("You have already used this letter!");
            }
        }
        if (round.isWon()) {
            System.out.println("Congratulations, you won! Word: " + correctWord);
        } else {
            System.out.println("Mistakes: " + round.getMistakes() + "/" + round.getMaxMistakes());
            System.out.println("You lost! Word: " + correctWord);
        }
        DrawHangman.draw(round.getMistakes());
    }

    public static void main(String[] args) {
        boolean play = true;
        WordProvider wordProvider;
        try {
            wordProvider = new WordProvider();
        } catch (IOException e) {
            System.out.println("Can't read file: " + e.getMessage());
            return;
        }
        if (!wordProvider.hasWords()) {
            System.out.println("No words available. Can't start the game");
            return;
        }
        Scanner scanner = new Scanner(System.in);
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
                case 1 -> startGame(wordProvider, scanner);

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
