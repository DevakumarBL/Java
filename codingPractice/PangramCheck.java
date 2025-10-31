package codingPractice;

import java.util.*;

public class PangramCheck {
    public static void main(String[] args) {
        String sentence = "The quick brown fox jumps over the lazy dog";

        // Convert to lowercase and remove non-letter characters
        sentence = sentence.toLowerCase().replaceAll("[^a-z]","");

        char[] chars = sentence.toCharArray();
        // Use a Set to store unique letters
        Set<Character> letters = new HashSet<>();

        for (char ch : chars) {
            letters.add(ch);
        }

        // Check if all 26 alphabets are present
        if (letters.size() == 26)
            System.out.println("The sentence is a Pangram");
        else
            System.out.println("The sentence is NOT a Pangram");
    }
}

