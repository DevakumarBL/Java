package codingPractice;

import java.util.*;

public class AnagramCheck {
    public static void main(String[] args) {
        String str1 ="Listen";
        String str2 ="silent";

        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        String sorted1 = new String(arr1);
        String sorted2 = new String(arr2);

        if (Arrays.equals(arr1,arr2)){
            System.out.println(sorted1 + " and " + sorted2 + " program is Anagram");
        }else {
            System.out.println(sorted1 + " and " + sorted2 + " program is not anagram");
        }
    }
}
