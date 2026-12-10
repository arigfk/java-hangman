import java.util.HashSet;
import java.util.Set;

public class GameRound {
    private final Set<Character> usedLetters;
    private final String correctWord;
    private final char[] maskedWord;
    private int mistakes = 0;
    private static final int MAX_MISTAKES = 6;

    GameRound(String correctWord) {
        usedLetters = new HashSet<>();
        this.correctWord = correctWord;
        maskedWord = new char[correctWord.length()];
        for (int i = 0; i < correctWord.length(); i++) {
            maskedWord[i] = '_';
        }
    }

    boolean isWon() {
        return getMaskedWord().equals(correctWord);
    }

    boolean isLost() {
        return mistakes >= MAX_MISTAKES;
    }

    int getMistakes() {
        return mistakes;
    }

    int getMaxMistakes() {
        return MAX_MISTAKES;
    }

    Set<Character> getUsedLetters() {
        return Set.copyOf(usedLetters);
    }

    GuessLetterResult guessLetter(char letter) {
        if (!usedLetters.add(letter)) {
            return GuessLetterResult.ALREADY_USED;
        }
        boolean hasLetter = false;
        for (int i = 0; i < correctWord.length(); i++) {
            char symbol = correctWord.charAt(i);
            if (symbol == letter) {
                hasLetter = true;
                maskedWord[i] = letter;
            }
        }
        if (hasLetter) {
            return GuessLetterResult.CORRECT;
        } else {
            mistakes++;
            return GuessLetterResult.INCORRECT;
        }
    }

    public String getMaskedWord() {
        return new String(maskedWord);
    }

}
