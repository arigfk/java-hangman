public class GameRound {
    private final String correctWord;
    private final char[] maskedWord;
    private int mistakes = 0;
    private static final int MAX_MISTAKES = 6;

    GameRound(String correctWord) {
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

    boolean guessLetter(char letter) {
        boolean hasLetter = false;
        for (int i = 0; i < correctWord.length(); i++) {
            char symbol = correctWord.charAt(i);
            if (symbol == letter) {
                hasLetter = true;
                maskedWord[i] = letter;
            }
        }
        if (hasLetter) {
            return true;
        } else {
            mistakes++;
            return false;
        }
    }

    public String getMaskedWord() {
        return new String(maskedWord);
    }

}
