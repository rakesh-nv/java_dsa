
// find all the subsets of an array

import java.util.ArrayList;
import java.util.List;

public class backTracing {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        List<List<Integer>>List = subsets(arr);
        System.out.println(List);
        // Output: [[], [1], [2], [1, 2], [
    }
    static List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> resultList = new ArrayList<>();

        dfs(nums, 0, new ArrayList<>(), resultList);
        return resultList;
    }

    static void dfs(int[] nums, int idx, List<Integer> current, List<List<Integer>> resultList) {


        if (idx == nums.length) {
            resultList.add(new ArrayList<>(current));
            return;
        }

        current.add(nums[idx]);
        dfs(nums, idx + 1, current, resultList);
        
        current.remove(current.size() - 1);
        dfs(nums, idx + 1, current, resultList);
  
    }

}
