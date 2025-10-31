package ExceptionHandling;

import java.util.Scanner;

public class ThrowLearning {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Program Start ");
        try{
            System.out.println(" Enter Age :");
            int age = sc.nextInt();
            if (age<0){
                throw  new IllegalArgumentException("Age Can't Accept Negative");

            }else {
                System.out.println(" Your Age is "+age );
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            sc.close();
            System.out.println("Program end ");
        }
    }
}
