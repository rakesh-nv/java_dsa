package strings;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import LeetCode.removePrintLargest;

public class basics {
    public static void main(String[] args) {

        String str = "aabbcdef";
        // Find the first non repeating character in a string
        // char res = notRepeatingCharacter(str);
        // System.out.println(res);

        // Frequency of charecters in a string
        // Map<Character, Integer> res1 = frequencyOcCharacres(str);
        // System.out.println(res1);

        // remoce duplicate
        // System.out.println(removeDuplicate(str));

        // check anagram
        // System.out.println(checkAnagram("listen", "silent"));

        // bubble sort
        // int[] arr = {5,9,2,1,0};
        // int[] res = bubbleSort(arr);
        // for (int i : res) {
        // System.out.print(i);
        // }

        // selection sort
        // int[] arr = { 5, 9, 2, 1, 0 };
        // int[] res = selectionSort(arr);
        // for (int i : res) {
        // System.out.print(i);
        // }

        // second largerst number in an array
        // int[] arr = { 5, 9, 2, 1, 0 };
        // System.out.println(secondLargest(arr));

        // missing number from an array
        int[] arr = { 1, 2, 4, 5, 6 };
        int n = 6;
        System.out.println(missingnum(arr, n));

        // reverse each word in a sentence
        String s = "Welcome to the world of Java";
        System.out.println(reverseEachWord(s));
    }

    // first not repeting character
    private static char notRepeatingCharacter(String str) {
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        
        for (char c : map.keySet()) {
            if (map.get(c) == 1) {
                return c;
            }
        }
        return notRepeatingCharacter(str);
    }

    // frequency of charecters
    private static Map<Character, Integer> frequencyOcCharacres(String str) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        return map;
    }

    // remove duplicate from the string
    private static String removeDuplicate(String str) {
        String res = "";
        Set<Character> set = new HashSet<>();
        for (char c : str.toCharArray()) {
            set.add(c);
        }
        for (char c : set) {
            res += c;
        }
        return res;
    }

    // check two Strings are anagrams are not
    private static boolean checkAnagram(String str1, String str2) {

        char[] s1 = str1.toCharArray();
        char[] s2 = str2.toCharArray();
        Arrays.sort(s1);
        Arrays.sort(s2);

        if (Arrays.equals(s1, s2)) {
            return true;
        }

        return false;
    }

    private static int[] bubbleSort(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    private static int[] selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

        }
        return arr;
    }

    private static int secondLargest(int[] arr) {

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (Integer num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }
        return second;
    }

    private static int missingnum(int[] arr, int n) {
        int sum = n * (n + 1) / 2;
        for (int i : arr) {
            sum -= i;
        }
        return sum;
    }

    private static String reverseEachWord(String s) {
        String[] words = s.split(" ");
        StringBuilder res = new StringBuilder();
        for (String word : words) {
            res.append(new StringBuilder(word).reverse()).append(" ");
        }
        return res.toString().trim();
    }
}
