package codingPractice;

import java.util.Arrays;

public class ReverseNumber {
    public static void main(String[] args) {
        Integer [] number ={100,55,23,56,78,89,90};
        Arrays.sort(number);

       for (int i=number.length -1;i>=0;i--){

           System.out.print(" "+number[i]);

       }

        System.out.println();
        System.out.println("************************");

      for(int i:number){
          System.out.println(""+i);
      }
    }
}
