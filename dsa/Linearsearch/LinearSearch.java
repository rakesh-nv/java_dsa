package dsa.Linearsearch;

public class LinearSearch {
    public static void main(String[] args) {
        int[] nums = { 3, 5, 2, 5, 6, 7, 7 ,-3};
        int target = 7;
        System.err.println(linearSearch(nums, target));
        System.out.println(min(nums));

    }

    static int linearSearch(int[] arr, int target) {
        if (arr.length == 0) {
            return -1;
        }
        for (int i = 0; i < arr.length; i++) {

            int element = arr[i];

            if (element == target) {
                return i;
            }
        }
        return -1;
    }

    static int min(int[] arr){
       int min=arr[0];
       for(int i=0;i<arr.length;i++){
        if(arr[i]<min){
            min = arr[i];
        }
       }
       return min;
    }
}
