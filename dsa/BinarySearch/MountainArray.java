package dsa.BinarySearch;

// https://leetcode.com/problems/peak-index-in-a-mountain-array/description/
public class MountainArray {
    public static void main(String[] args) {
        int[] arr = { 0, 5, 7, 9, 10, 11, 12, 13, 14, 8, 6, 4 };
        int peakIndex = peakIndexInMountainArray(arr);
        System.out.println("Peak Index: " + peakIndex); // Output: 1

    }

    static int peakIndexInMountainArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] > arr[mid + 1]) {
                // we are in the decreasing part of the array
                end = mid;
            } else {
                // we are in the increasing part of the array
                start = mid + 1;
            }
        }
        return start;
    }
}
