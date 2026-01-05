import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Main app = new Main();

        // ===== TEST DATA =====
        String[] stringArray = {
                "apple",
                "banana",
                "kiwi",
                "strawberry",
                "pear",
                "melon"
        };

        String text =
                "apple Ant apricot banana hello sky abc aeiou bcdfg cba hello unique";

        // ===== TASK 1 =====
        System.out.println("Task 1: Strings shorter than average");
        app.printArray(app.findStringsByAverageLength(stringArray, true));

        System.out.println("Task 1: Strings longer than average");
        app.printArray(app.findStringsByAverageLength(stringArray, false));

        // ===== TASK 2 =====
        System.out.println("\nTask 2: Word with minimum unique characters");
        System.out.println(app.findWordWithMinUniqueChars(text));

        // ===== TASK 3 =====
        System.out.println("\nTask 3: Latin words with equal vowels and consonants");
        app.printArray(app.findWordsWithEqualVowelsAndConsonants(text));

        // ===== TASK 4 =====
        System.out.println("\nTask 4: Words with increasing character codes");
        app.printArray(app.findWordsWithIncreasingCharCodes(text));

        // ===== TASK 5 =====
        System.out.println("\nTask 5: Words with all unique characters");
        app.printArray(app.findWordsWithAllUniqueChars(text));
    }

    // TASK 1
    String[] findStringsByAverageLength(String[] input, boolean less) {
        double avg = 0;
        for (String s : input) {
            avg += s.length();
        }
        avg /= input.length;

        List<String> result = new ArrayList<>();
        for (String s : input) {
            if (less && s.length() < avg ||
                    !less && s.length() > avg) {
                result.add(s);
            }
        }
        return result.toArray(new String[0]);
    }

    // TASK 2
    String findWordWithMinUniqueChars(String input) {
        String[] words = input.split("\\s+");

        String result = words[0];
        int min = countUniqueChars(words[0]);

        for (String word : words) {
            int unique = countUniqueChars(word);
            if (unique < min) {
                min = unique;
                result = word;
            }
        }
        return result;
    }

    int countUniqueChars(String word) {
        Set<Character> set = new HashSet<>();
        for (char c : word.toCharArray()) {
            set.add(c);
        }
        return set.size();
    }

    // TASK 3
    String[] findWordsWithEqualVowelsAndConsonants(String input) {
        String[] words = input.split("\\s+");
        List<String> result = new ArrayList<>();

        for (String word : words) {
            if (!word.matches("[A-Za-z]+")) continue;

            int vowels = 0;
            int consonants = 0;

            for (char c : word.toLowerCase().toCharArray()) {
                if ("aeiouy".indexOf(c) >= 0) {
                    vowels++;
                } else {
                    consonants++;
                }
            }

            if (vowels == consonants) {
                result.add(word);
            }
        }
        return result.toArray(new String[0]);
    }

    // TASK 4
    String[] findWordsWithIncreasingCharCodes(String input) {
        String[] words = input.split("\\s+");
        List<String> result = new ArrayList<>();

        for (String word : words) {
            boolean increasing = true;

            for (int i = 0; i < word.length() - 1; i++) {
                if (word.charAt(i) >= word.charAt(i + 1)) {
                    increasing = false;
                    break;
                }
            }

            if (increasing) {
                result.add(word);
            }
        }
        return result.toArray(new String[0]);
    }

    // ==========================================================
    // TASK 5
    String[] findWordsWithAllUniqueChars(String input) {
        String[] words = input.split("\\s+");
        List<String> result = new ArrayList<>();

        for (String word : words) {
            if (countUniqueChars(word) == word.length()) {
                result.add(word);
            }
        }
        return result.toArray(new String[0]);
    }

    // ==========================================================
    void printArray(String[] array) {
        if (array.length == 0) {
            System.out.println("(empty)");
            return;
        }
        for (String s : array) {
            System.out.println(s);
        }
    }
}
