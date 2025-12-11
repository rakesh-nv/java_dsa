package dsa.BinarySearch;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {2,4,6,9,11,12,14,20,36,48};
        int target = 11;
        System.out.println(bs(arr,target));
    }

    static int bs(int[] arr, int target){
        int left = 0;
        int rite = arr.length -1;

        while(left <= rite){
            int mid = left + (rite - left)/2;
            if(target < arr[mid]){
                rite = mid-1;
            }else if(target > arr[mid]){
                left = mid+1;
            }else{
                return mid;
            }
        }
        return -1;
    }
}
