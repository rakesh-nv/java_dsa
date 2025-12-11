package dsa.Linearsearch;

public class EvenDigits {
    public static void main(String[] args) {
        int[] nums = { 555, 901, 4829, 1771 };
        System.out.println(findNumbers(nums));

    }

    static int findNumbers(int[] nums) {
        int count = 0;
        for (int num : nums) {
            if (even(num)) {
                count++;
            }
        }
        return count;
    }

    static boolean even(int num){
        return digits(num)%2==0;
    }

    static int digits(int num){
       int  count =0;
       while (num>0) {
        count ++;
        num = num /10;
       }

        return count;
    }

}
