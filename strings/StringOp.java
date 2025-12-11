package strings;

import java.util.HashMap;
import java.util.Map;

public class StringOp {
    public static void main(String[] args) {
        // String str = "hello world";
        // System.out.println(capitalizeFirstAndLast(str));
        // find frequency of each character
        String str1 = "hello world";

        String res = capitalizeFirstAndLast("kldfskl kdsljfkl fdslf");
        System.out.println(res);
        // Map<Character,Integer> res = findFrequency(str1);
        // for(Map.Entry<Character,Integer> entry : res.entrySet()){
        // System.out.println(entry.getKey() + " : " + entry.getValue());
        // }

    }

    static String capitalizeFirstAndLast(String str) {
        String[] words = str.split(" ");
     
        String newstr = "";

        for (String word : words) {
            if (word.length() == 1) {
                newstr = newstr + word.toUpperCase() + " ";

            } else {
                String firststr = word.substring(0, 1).toUpperCase();
                String midstr = word.substring(1, word.length() - 1);
                String laststr = word.substring(word.length() - 1).toUpperCase() + " ";
                newstr += firststr + midstr + laststr;
            }
        }
        return newstr;
    }

    static Map<Character, Integer> findFrequency(String str) {

        Map<Character, Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            if (ch != ' ') {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }
        return map;
    }
}
