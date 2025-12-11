package LeetCode;

import java.util.Arrays;

public class RemoveDupinArray {
    public static void main(String[] args) {
        int[] arr = {2,2,2,2,4,5,7,7,7};

        int[] count = removeDuplicates(arr);
        System.out.println(Arrays.toString(count));
        
    }
     static int[] removeDuplicates(int[] nums) {
        int rd =0;
        for(int i=1;i<nums.length;i++){
            if(nums[rd] != nums[i]){
                rd++;
                nums[rd]=nums[i];
            }
        }
        
        int[] result = new int[rd + 1];

        for(int i=0;i<result.length;i++){
            result[i] = nums[i];
        }   
        return result;
        
    }
  


    
}
