package strings;

import java.util.HashSet;
import java.util.Set;

public class longestSubstring {
    public static void main(String[] args) {
        String str = "jiohiuhiabcdefgabs";

        System.out.println(sub(str));
    }

    private static int sub(String str) {

        Set<Character> set = new HashSet<>();
        int max = 0;
        int left = 0;
        String maxStr="";

        for (int right = 0; right < str.length(); right++) {
            while (set.contains(str.charAt(right))) {
                set.remove(str.charAt(left));
                left++;
            }

            set.add(str.charAt(right));
            max = Math.max(max, right-left+1);
            maxStr = str.substring(left, right+1);
        }
        System.out.println(maxStr);
        return max;
    }
}
