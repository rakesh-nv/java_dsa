package LeetCode;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class ThoSum {

    public static void main(String[] args) {

        int[] arr = { 2, 7, 11, 15 };
        int target = 9;

      int[] res =   twoSum(arr, target);
      System.out.println(Arrays.toString(res));
    }

    public static int[] twoSum(int[] arr, int target) {


        for (int i = 0; i < arr.length ; i++) {
            for (int j = i+1; j < arr.length ; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[] { i, j };
                }
            }
        }
        return null;
    }
}
