package codingPractice;

public class Palindrome {
    public static void main(String[] args) {
        String name = "madam";
        String nameRev = "";
        for (int i = name.length() -1; i >=0; i--){
            nameRev += name.charAt(i);
        }
        if(name.equals(nameRev)){
            System.out.println("YES,"+ name +" and "+nameRev+ " is matched so it is  PALINDROME");
        }else {
            System.out.println("NO," + name + " and " + nameRev + " is not matched so it is NOT A PALINDROME");
        }
    }
}
