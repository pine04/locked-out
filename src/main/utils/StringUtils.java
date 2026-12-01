package utils;

import java.util.Arrays;
import java.util.List;

/**
 * A utility class containing helper string functions.
 *
 * @author Quang Tung Ta
 */
public class StringUtils {
    /**
     * Joins a group of nouns into a single string using commas and/or 'and'.
     * <p>
     * If the list has one noun, the noun itself is returned.
     * <p>
     * If the list has two nouns, the nouns are joined by 'and' without commas. (Example: apples and oranges.)
     * <p>
     * If the list has three or more nouns, they are joined by commas and the conjunction 'and' is added before the last
     * noun. An Oxford comma is placed before the 'and'. (Example: apples, oranges, and bananas.)
     *
     * @param nouns The list of nouns to join.
     * @return A string of joined nouns.
     */
    public static String joinWithAnd(List<String> nouns) {
        if (nouns.isEmpty()) {
            return "";
        }

        if (nouns.size() == 1) {
            return nouns.getFirst();
        }

        if (nouns.size() == 2) {
            return String.join(" and ", nouns);
        }

        return String.join(", ", nouns.subList(0, nouns.size() - 1)) + ", and " + nouns.getLast();
    }

    /**
     * Splits the input string by the provided separator, then removes duplicates. All output strings are stripped of
     * whitespaces and blanks are removed.
     *
     * @param inputString The input string.
     * @param separator   The string that acts as
     * @return A list of deduped strings.
     */
    public static List<String> splitAndDedupe(String inputString, String separator) {
        return Arrays.stream(inputString.split(separator))
                .map(String::strip)
                .filter(s -> !s.isBlank())
                .distinct()
                .toList();
    }

    /**
     * Capitalizes the first letter of the input string.
     *
     * @param inputString The string to capitalize.
     * @return The capitalized string.
     */
    public static String capitalize(String inputString) {
        if (inputString.isBlank()) {
            return inputString;
        }
        return inputString.substring(0, 1).toUpperCase() + inputString.substring(1);
    }
}
