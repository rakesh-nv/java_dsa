package LeetCode;

public class findOriginaltypo {
    public static void main(String[] args) {
        String str= "abbcccc";

        System.out.println(possibleStringCount(str));
    }

    static int possibleStringCount(String word){
        int res = 1;

        for(int i=0;i<word.length()-1;i++){
            if(word.charAt(i) == word.charAt(i+1)){
                res++;
            }
        }
        return res;
    }
}
