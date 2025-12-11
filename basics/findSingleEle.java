public class findSingleEle {
    public static void main(String[] args) {

        int[] arr = { 1, 1, 2, 2, 3, 4, 4, 8, 8, 0 };

        int res = findSingle(arr);
        System.out.println(res);
    }

    public static int findSingle(int[] nums) {

        int i = 0;
        System.out.println(nums.length);
        while (i < nums.length - 1) {
            if (nums[i] == nums[i + 1]) {
                i = i + 2;
            } else {
                return nums[i];
            }
        }
        if (nums.length % 2 != 0) {
            return nums[nums.length - 1];
        }

        return -1;
    }
}