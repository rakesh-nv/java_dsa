package dsa.Linearsearch;

import java.util.Arrays;

public class SearchIn2dArr {
    public static void main(String[] args) {
        int[][] arr = { { 23, 4, 1 },
                { 18, 12, 3, 9 },
                { 78, 99, 34, 56 },
                { 18, 12 },
        };
        int target = 4;
        System.out.println(Arrays.toString(search(arr,target)));
        System.out.println(minValue(arr));
    }
    static int[] search(int[][] arr,int target){

        for(int row = 0; row<arr.length;row++){
            for(int col =0; col<arr[row].length;col++){
                if((arr[row][col])==target){
                    return new int[]{row,col};
                }
            }
        }
        return new int[]{-1,-1};
    }

    static int minValue(int[][] arr){
        int min = Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            for(int j =0; j<arr[i].length;j++){
                if((arr[i][j])<min){
                    min = arr[i][j];
                }
            }
        }
        return min;
    }
}

