package ua.kpi.comsys.collections;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

public class WordCounter {

    private static final Pattern NON_ALPHANUMERIC_LATIN = Pattern.compile("[^a-zA-Z0-9]+");

    public Map<String, Integer> countWords(List<String> textLines) {
        if (textLines == null) {
            throw new IllegalArgumentException("textLines cannot be null");
        }

        Map<String, Integer> wordFrequencies = new HashMap<>();
        for (String line : textLines) {
            if (line == null || line.isEmpty()) {
                continue;
            }
            String[] tokens = NON_ALPHANUMERIC_LATIN.split(line);
            for (String token : tokens) {
                if (token.isEmpty()) {
                    continue;
                }
                String normalized = token.toLowerCase(Locale.ROOT);
                wordFrequencies.merge(normalized, 1, Integer::sum);
            }
        }
        return wordFrequencies;
    }

    public Set<String> getUniqueWords(List<String> textLines) {
        if (textLines == null) {
            throw new IllegalArgumentException("textLines cannot be null");
        }
        return new HashSet<>(countWords(textLines).keySet());
    }
}
