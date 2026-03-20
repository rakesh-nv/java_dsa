package LeetCode;

import java.util.Arrays;

public class FirstAndLastPosition {
    public static void main(String[] args) {

        int[] arr = { 5, 7, 7, 7, 8, 8, 10, };
        int target = 7;
        int[] ans = searchRange(arr, target);
        System.out.println(Arrays.toString(ans));

    }

    static int[] searchRange(int[] nums, int target) {

        int[] result = { -1, -1 };
        result[0] = findFirst(nums, target);
        result[1] = findLast(nums, target);
        return result;
    }

    static int findFirst(int[] nums, int target) {
        int index = -1;
        int start = 0, end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target <= nums[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
            if (nums[mid] == target)
                index = mid;
        }
        return index;
    }

    static int findLast(int[] nums, int target) {
        int index = -1;
        int start = 0, end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target >= nums[mid]) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
            if (nums[mid] == target)
                index = mid;
        }
        return index;
    }

}
