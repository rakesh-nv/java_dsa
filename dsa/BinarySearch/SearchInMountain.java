package dsa.BinarySearch;

// https://leetcode.com/problems/find-in-mountain-array/
public class SearchInMountain {
    public static void main(String[] args) {

    }

    static int findInMountainArray(int target, int[] arr) {
        int peak = peakIndexInMountainArray(arr);
        int firsttry = bs(arr,target,0,peak);
        if(firsttry != -1) {
            return firsttry; // Found in the increasing part
        }   

        return bs(arr, target, peak+1, arr.length-1);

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
 static int bs(int[] arr, int target, int start , int end) {
        

        boolean isAsc = arr[start] < arr[end];

        while (start <= end) {

            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (isAsc) {
                if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if (target > arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }
        return -1;
    }
}
