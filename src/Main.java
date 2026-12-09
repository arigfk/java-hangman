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
                        if (round.isLetterUsed(letter)) {
                            System.out.println("You have already used this letter!");
                            continue;
                        }
                        if (round.guessLetter(letter)) {
                            System.out.println("Good job!");
                        } else {
                            System.out.println("Try again!");
                        }
                    }
                    if (round.isWon()) {
                        System.out.println("Congratulations, you won! Word: " + correctWord);
                    } else {
                        System.out.println("You lost! Word: " + correctWord);
                    }
                    DrawHangman.draw(round.getMistakes());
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
