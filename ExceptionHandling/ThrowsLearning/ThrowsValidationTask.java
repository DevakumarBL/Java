package ExceptionHandling.ThrowsLearning;

import java.util.Scanner;

class NameInvaildException extends Exception {
    public NameInvaildException(String message) {
        super(message);
    }
}
class AgeInvalidException extends Exception {
    public AgeInvalidException(String message) {
        super(message);
    }
}
class EmailInvalidException extends Exception{
    public EmailInvalidException(String message){
        super(message);
    }
}
class PasswordInvalidException extends Exception {
    public PasswordInvalidException(String message) {
        super(message);
    }
}
class ConfirmPasswordInvalidException extends Exception {
    public ConfirmPasswordInvalidException(String message) {
        super(message);
    }
}
class CandidateDetails {
    public void name(String name) throws NameInvaildException {
        if (!name.equalsIgnoreCase("deva")) {
            throw new NameInvaildException("Invalid User Name: " + name);
        } else {
            System.out.println(name + " is a Valid User");
        }
    }
    public void age(int age) throws AgeInvalidException {
        if (age < 18 || age > 50) {
            throw new AgeInvalidException("Invalid user age: " + age);
        } else {
            System.out.println("Valid age: " + age);
        }
    }
    public void email(String email)throws EmailInvalidException{
        if (!email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")){
            throw new EmailInvalidException(" Invalid User Email :"+email);
        }else {
            System.out.println(" Valid User Email : "+email);
        }
    }
    public void password(String password) throws PasswordInvalidException {
        if (password.matches("\"^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\\\S+$).{8,20}$\"")) {
            throw new PasswordInvalidException("Invalid password: " + password);
        } else {
            System.out.println("Valid password: " + password);
        }
    }
    public void confirmPassword(String password, String confirmPassword)
            throws ConfirmPasswordInvalidException {
        if (!confirmPassword.equals(password)) {
            throw new ConfirmPasswordInvalidException("Confirm password does not match: " + confirmPassword);
        } else {
            System.out.println("Password confirmed successfully: " + confirmPassword);
        }
    }
}

public class ThrowsValidationTask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CandidateDetails cd = new CandidateDetails();
while (true)
            try {

                System.out.println("Enter Candidate Name: ");
                String name = sc.nextLine();
                cd.name(name);

                System.out.println("Enter Candidate Age: ");
                int age = sc.nextInt();
                cd.age(age);
                sc.nextLine();

                System.out.println(" Enter Candidate Email : ");
                String email = sc.nextLine();
                cd.email(email);

                System.out.println("Enter Password: ");
                String password = sc.nextLine();
                cd.password(password);

                System.out.println("Enter Confirm Password: ");
                String confirmPassword = sc.nextLine();
                cd.confirmPassword(password, confirmPassword);
break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
    }
}
