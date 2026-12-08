import java.util.Random;

public class WordProvider {
    private final String[] words = { "apple", "computer", "window",  "phone", "keyboard", "house",  "table", "water", "school" };
    private final Random rand = new Random();
    public String getRandomWord() {
        int randomIndex = rand.nextInt(words.length);
        return words[randomIndex];
    }
}
