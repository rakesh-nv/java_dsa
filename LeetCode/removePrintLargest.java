package LeetCode;

import java.util.HashSet;
import java.util.Set;



public class removePrintLargest {
    public static void main(String[] args) {
        int[] arr = { -1, -2,-7,0};
        int largest = findLargest(arr);
        System.out.println("Largest number: " + largest);
    }

    public static int findLargest(int[] arr) {
        int result = 0;
        int largNegativeNum = Integer.MIN_VALUE;

        Set<Integer> set = new HashSet<>();

        for (int number : arr) {
            if (number > 0) {
                set.add(number);
            }else{
                largNegativeNum = Math.max(largNegativeNum, number);
            }
        }

        for (int number : set) {
            result += number;
        }

        return result == 0 ? largNegativeNum : result;
    }

}
