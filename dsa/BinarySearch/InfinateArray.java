package dsa.BinarySearch;

public class InfinateArray {
    public static void main(String[] args) {
        int[] arr = { 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27,
                28, 29, 30 };
        int target = 18;
        System.out.println("Element found at index: " + search(arr, target));
    }

    static int search(int[] arr, int target) {
        int start = 0;
        int end = 1;

        while (arr[end] < target) {
            int temp = end + 1;
            end = end + (end - start+1) * 2; // Double the ran
            start = temp;
        }
        return BinarySearch(arr, target, start, end);
    }

    static int BinarySearch(int[] arr, int target, int start, int end) {

        while (start <= end) {
            
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            }
        }
        return -1;
    }


}
