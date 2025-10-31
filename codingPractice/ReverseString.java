package codingPractice;

public class ReverseString {
    public static void main(String[] args) {
        String s = "deva";
        String revStr="";
        String str="";

        for ( int i=s.length()-1; i>=0;i--){
           revStr += s.charAt(i);
        }
        System.out.println("Reversed String: "+revStr.toUpperCase());

        for (int i=0;i< s.length();i++){
            str += s.charAt(i);
        }
        System.out.println("Normal Iterator: "+str.toUpperCase());
    }
}
