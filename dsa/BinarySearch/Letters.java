package dsa.BinarySearch;

public class Letters {
     public static void main(String[] args) {
        char[] letters = {'c', 'f', 'j'};
        char target = 'g';
        System.out.println(nextGreatestLetter(letters, target));        
    }

    static char nextGreatestLetter(char[] arr, int target){
        int start = 0;
        int end = arr.length -1;

        while(start <= end){
            int mid = start + (end - start) / 2;
            if(target < arr[mid]){
                end = mid -1;
            }else{
                start = mid + 1;
            }
        }
        return arr[start % arr.length];
    }
}
