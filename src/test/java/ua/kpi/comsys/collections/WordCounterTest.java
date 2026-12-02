package ua.kpi.comsys.collections;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WordCounterTest {

    private WordCounter wordCounter;

    @BeforeEach
    void setUp() {
        wordCounter = new WordCounter();
    }

    @Test
    void countWords_shouldCountFrequenciesIgnoringCaseAndPunctuation() {
        List<String> lines = List.of(
                "Hello, world! Hello Java.",
                "JAVA 25 is fast; java25 rocks!"
        );

        Map<String, Integer> result = wordCounter.countWords(lines);

        Map<String, Integer> expected = Map.of(
                "hello", 2,
                "world", 1,
                "java", 2,
                "25", 1,
                "is", 1,
                "fast", 1,
                "java25", 1,
                "rocks", 1
        );
        assertEquals(expected, result);
    }

    @Test
    void countWords_shouldIgnoreEmptyTokensAndNonLatinCharacters() {
        List<String> lines = List.of(
                "   --- !!! ???   ",
                "Привіт, world! Тест123 test123."
        );

        Map<String, Integer> result = wordCounter.countWords(lines);

        Map<String, Integer> expected = Map.of(
                "world", 1,
                "123", 1,
                "test123", 1
        );
        assertEquals(expected, result);
    }

    @Test
    void countWords_shouldReturnEmptyMapForEmptyInput() {
        assertTrue(wordCounter.countWords(Collections.emptyList()).isEmpty());
        assertTrue(wordCounter.countWords(List.of("", "   ")).isEmpty());
    }

    @Test
    void countWords_shouldHandleNullElementsInsideListSafely() {
        List<String> lines = Arrays.asList("Java", null, "java");

        Map<String, Integer> result = wordCounter.countWords(lines);

        assertEquals(Map.of("java", 2), result);
    }

    @Test
    void getUniqueWords_shouldReturnSetOfUniqueNormalizedWords() {
        List<String> lines = List.of(
                "Stream API, Collections API!",
                "stream-api & collections"
        );

        Set<String> result = wordCounter.getUniqueWords(lines);

        assertEquals(Set.of("stream", "api", "collections"), result);
    }

    @Test
    void getUniqueWords_shouldReturnEmptySetForEmptyInput() {
        assertTrue(wordCounter.getUniqueWords(Collections.emptyList()).isEmpty());
    }

    @Test
    void methods_shouldThrowIllegalArgumentExceptionWhenInputIsNull() {
        assertThrows(IllegalArgumentException.class, () -> wordCounter.countWords(null));
        assertThrows(IllegalArgumentException.class, () -> wordCounter.getUniqueWords(null));
    }
}

