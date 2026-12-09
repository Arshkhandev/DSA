import java.util.Scanner;

public class LongestPlaidromeSubstring {

    public static int  ExpendAroundCenter(String st,int left,int right){
        while(left >= 0 && right < st.length() && st.charAt(left) == st.charAt(right)){
            left--;
            right++;
        }
        return right-left-1;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String : ");
        String st = sc.nextLine();
        int max = 0;
        int start =0;
        for(int i=0;i<st.length();i++){
            int Oddpalidrome = ExpendAroundCenter(st,i,i);
            int Evenpalidrome = ExpendAroundCenter(st,i,i+1);
            int len =  Math.max(Oddpalidrome,Evenpalidrome);

            if(len > max){
            max = len;
            start = i - (len - 1) / 2;
        }
        }
       String sub =  st.substring(start,start + max);
       System.out.println("LongestPalidromeicSubstring :" + sub);
        
    }
}
