import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Random;
import java.util.List;
import java.nio.file.Path;

public class WordProvider {
    private final Path path = Path.of("resources/words.txt");
    private final List<String> words;
    private final Random rand = new Random();

    WordProvider() throws IOException {
        words = loadWords();
    }

    public boolean hasWords() {
        return !words.isEmpty();
    }

    private List<String> loadWords() throws IOException {
        List<String> wordsBeforeFilter = Files.readAllLines(path);
        List<String> wordsAfterFilter = new ArrayList<>();
        for (String word: wordsBeforeFilter) {
            boolean needAdd = true;
            if (word.length() >= 3) {
                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) > 'z' || word.charAt(i) < 'a') {
                        needAdd = false;
                        break;
                    }
                }
                if (needAdd) {
                    wordsAfterFilter.add(word);
                }
            }
        }
        return wordsAfterFilter;
    }

    public String getRandomWord() {
        int randomIndex = rand.nextInt(words.size());
        return words.get(randomIndex);
    }
}
