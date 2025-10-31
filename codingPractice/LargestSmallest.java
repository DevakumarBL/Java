package codingPractice;

public class LargestSmallest {
    public static void main(String[] args) {
        int[] arr = {5, 9, 2, 8, 1, 10};
        int largest = arr[0];
        int smallest = arr[0];

        for (int num : arr) {
            if (num > largest)
                largest = num;
            if (num < smallest)
                smallest = num;
        }

        System.out.println("Largest: " + largest);
        System.out.println("Smallest: " + smallest);
    }
}
