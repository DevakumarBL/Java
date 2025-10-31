package ExceptionHandling;

import java.util.Scanner;

public class AuthenticationUsingThrow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println(" Enter UserId : ");
            String userId = sc.next();
            System.out.println(" Enter UserPassword : ");
            String userPassword = sc.next();

            if (userId.equalsIgnoreCase("deva")&& userPassword.equals("123")){
                System.out.println(" Hello DEVA");
            }else {
                throw new IllegalArgumentException(" Invalid username and password ");
            }
        }
        catch(IllegalArgumentException e){
            System.out.println("Authentication is Failed ."+e.getMessage());
        }
        catch(Exception e){
            System.out.println("Invalid"+e);
        }
        finally {
            sc.close();
        }
    }
}
