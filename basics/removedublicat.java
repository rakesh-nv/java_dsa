

public class removedublicat {
    public static void main(String[] args) {
        String str = "Hello World";

        String res = removeDuplicates(str);
        System.out.println(res);

    }

    public static String removeDuplicates(String str) {

        String result = "";

        for(int i=str.length()-1; i>=0; i--){
            result += str.charAt(i);
        }
        return result.toString();
    
    }
}
