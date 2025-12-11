package strings;

public class StrLength {
    public static void main(String[] args) {
        String str = "Hello world";
        int StrLength=0;

        for(char ch : str.toCharArray()){
            StrLength++;

        }
        System.out.println("Length of the string is: " + StrLength  );

        
    }
}
