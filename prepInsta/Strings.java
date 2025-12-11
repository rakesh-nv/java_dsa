package prepInsta;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Strings {
    public static void main(String[] args) {
        // String s = "$P*r;e..pi, ns'ta^?";

        // // removeCharecters(s);
        // String res = capitalizeFirstAndLast("kldfskl kdsljfkl fdslf");
        // System.out.println(res);

        // longestNonRepetingSubString("abcabcbb");

        lengthOfLongestSubstring("pwwkewxpw");

    }

    public static void longestNonRepetingSubString(String s) {
        int left = 0, start = 0, max = 0;
        Map<Character, Integer> map = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            if (map.containsKey(c))
                left = Math.max(left, map.get(c) + 1);


            map.put(c, right);

            if (right - left + 1 > max) {
                max = right - left + 1;
                start = left;
            }
        }
        System.out.println(s.substring(start, start + max));
    }

    public static void removeCharecters(String s) {
        String str = "";

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) < 'A' || s.charAt(i) > 'Z' && s.charAt(i) < 'a' || s.charAt(i) > 'z') {
                continue;
            } else {
                str += s.charAt(i);
            }
        }
        System.out.println(str);
    }

    public static String capitalizeFirstAndLast(String str) {
        String[] words = str.split(" ");

        String newStr = "";

        for (String word : words) {
            if (word.length() == 1) {
                newStr = newStr + word.toUpperCase() + " ";
            } else {
                String firstChar = word.substring(0, 1).toUpperCase();
                String middleStr = word.substring(1, word.length() - 1);
                String lastChar = word.substring(word.length() - 1).toUpperCase() + " ";
                newStr += firstChar + middleStr + lastChar;
            }
        }

        return newStr;
    }

    public static void lengthOfLongestSubstring(String s) {

        Set<Character> charSet = new HashSet<>();

        int maxLength = 0;
        int left = 0;
        String maxStr = "";

        for (int right = 0; right < s.length(); right++) {

            while (charSet.contains(s.charAt(right))) {
                charSet.remove(s.charAt(left));
                left++;
            }

            charSet.add(s.charAt(right));

            maxLength = Math.max(maxLength, right - left + 1);
            String currentStr = s.substring(left, right + 1);
            
            if (currentStr.length() > maxStr.length()) {
                maxStr = currentStr;
            }
        }
        System.out.println(maxLength);
        System.out.println(maxStr);
    }

}
