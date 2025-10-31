package codingPractice;

public class CountVowels {
    public static void main(String[] args) {
        String str = "JAVA PROGRAMMING";
        int vowels = 0;
        str = str.toLowerCase();
        for (int i=0; i<str.length();i++){
            char ch = str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='0'||ch=='u'){
                vowels++;
            }
        }
        System.out.println("vowels count: "+vowels);
    }
}
