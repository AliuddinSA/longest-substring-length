import java.util.*;
import java.util.HashSet;

public class LongestSubstringWithoutRepeating {

    public static String longestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int left = 0;

        int maxLength = 0;
        int bestStart = 0;

        for (int right = 0; right < s.length(); right++) {
            char current = s.charAt(right);

            while (set.contains(current)) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(current);

            int currentLength = right - left + 1;

            if (currentLength > maxLength) {
                maxLength = currentLength;
                bestStart = left;
            }
        }

        return s.substring(bestStart, bestStart + maxLength);
    }

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       System.out.println("Enter the String : ");

       String s = sc.nextLine();

       System.out.println(longestSubstring(s));
    }
}
