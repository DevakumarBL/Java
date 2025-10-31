package codingPractice;

import java.util.HashSet;
import java.util.Set;
public class FindDuplicateNumber {
    public static void main(String[] args) {
        int [] num = {2,4,5,2,3,4,1,5,10,6};
//        System.out.println("Duplicate Numbers : ");
//        for (int i = 0; i < num.length;i++){
//            for (int j = i+1;j < num.length;j++){
//                if (num[i] == num[j]){
//                    System.out.println(num[i]+"");
//                }
//            }
//        }

        Set<Integer> nonDup = new HashSet<>();
        Set<Integer> dup = new HashSet<>();

        for (int i :num){
            if (!nonDup.add(i)){
                dup.add(i);
            }
        }
        System.out.println("non-dup values : "+nonDup);
        System.out.println("dup values : "+dup);
    }
}
