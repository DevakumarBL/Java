package codingPractice;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SortedNumber {
    public static void main(String[] args) {
        Integer [] num = {56,98,1,45,32,100,87,23};

        Set<Integer> sortedNumber = new TreeSet<>(Arrays.asList(num));
        System.out.println("Sorted number are : "+sortedNumber);

        Integer [] num1 = {1,1,1,33,3,33,45,54,45,45,54,65,78,87,87,98,98,98};

        Set<Integer> dup = new LinkedHashSet<>(Arrays.asList(num1));
        System.out.println("After remove duplicates "+dup);

    }
}
