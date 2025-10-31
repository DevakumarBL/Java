package codingPractice;

public class CharFrequency {
    public static void main(String[] args) {
        String str ="Devakumar";

        str = str.toLowerCase();
        char[] chars =str.toCharArray();

        System.out.println("counting the number of frequency");

        for (int i = 0;i<chars.length;i++){
            if (chars[i]=='0')
            continue;
            int count = 1;

            for (int j= i+1;j<chars.length;j++){
                if (chars[i]==chars[j]){
                    count++;
                    chars[j]='0';
                }
            }
            if (chars[i] != '0' && chars[i] != ' ')
                System.out.println(chars[i] + " -> " + count);
        }

    }
}
