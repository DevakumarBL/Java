package codingPractice;

public class TwoPointer {
    public static void main(String[] args) {
        int [] arr = {2,7,11,15,4,13};
        int target =9;
        System.out.println("Target to get: "+target);
        for (int i = 0; i <arr.length;i++){
            for (int j=i+1;j <arr.length;j++){
                if (arr[i]+arr[j]==target){
                    System.out.println("index " + i +","+ j +","+"value " + arr[i]+ ","+arr[j]+ " target = "+target);
                }
            }
        }
    }
}
