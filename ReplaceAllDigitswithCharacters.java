import java.util.*;

public class ReplaceAllDigitswithCharacters {
    public static void  main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your String:");
        String str = sc.nextLine();
        StringBuilder sb = new StringBuilder(str);
        for(int i=1;i<str.length();i++){
            char ch = str.charAt(i);

            if(!Character.isLetter(ch)){

                // (char) a + 1 - 0 = b
                char sh = (char) (str.charAt(i-1) + (ch - '0'));
                sb.setCharAt(i, sh);
            }
        }
       System.out.print(sb);
    }
}

