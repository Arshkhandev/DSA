import java.util.HashSet;
import java.util.Scanner;

public class Longestsubwithrepchara {

    public static int LSWC(String st) {
        int left = 0;
        int maxlen = 0;

        HashSet<Character> hash = new HashSet<>();

        for (int right = 0; right < st.length(); right++) {

            while (hash.contains(st.charAt(right))) {
                hash.remove(st.charAt(left));
                left++;
            }

            hash.add(st.charAt(right));
            maxlen = Math.max(maxlen, hash.size());
        }

        return maxlen;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String: ");
        String st = sc.nextLine();

        int answer = LSWC(st);

        System.out.println(answer);

        sc.close();
    }
}