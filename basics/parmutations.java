import java.util.ArrayList;
import java.util.List;
public class parmutations {
    
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        List<List<Integer>> permutations = permute(arr);
        System.out.println(permutations);
    }

    private static List<List<Integer>> permute(int[] arr) {

        List<List<Integer>> result = new ArrayList<>();
        dfs(arr, new ArrayList<>(), result);
        return result;
    }
                                                      //1,2,3                      //[[1,2,3]]
    private static void dfs(int[] nums, List<Integer> current, List<List<Integer>> result) {

        if(current.size() == nums.length){
            result.add(new ArrayList<>(current));
            return;
        }

        for(int number : nums){
            if(current.contains(number)){
                continue;
            }

            current.add(number);
            dfs(nums, current, result);
            current.remove(current.size()-1);

        }
    }
}
