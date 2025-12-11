package strings;

public class CountOvels {
    public static void main(String[] args) {
        // String str = "Hello World";
        // System.out.println(countVowels(str));
        // System.out.println(removeOvwels(str));
        // System.out.println(reverseString(str));
        // String str1 = "abcdcba";
        // System.out.println(palandrom(str1));

        // // remove Remove all characters from string except alphabets
        // String str2 = "Hello123 World!";
        // System.out.println(printOnlyAlphabers(str2));

        // Capitalize the first and last character of each word of a string
        String str3 = "hello world";
        // System.out.println(capitalizeFirstAndLast(str3));

        System.out.println(nonrepeatedChars(str3) );
    }


    static String nonrepeatedChars(String str) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);

            if (str.indexOf(currentChar) == str.lastIndexOf(currentChar)) {
                System.out.println(str.indexOf(currentChar)+ " " + str.lastIndexOf(currentChar));

                result.append(currentChar);
            }
        }
        return result.toString();
    }

    // static int countVowels(String str){
    //     int count =0;
    //     for(int i=0; i<str.length();i++){
    //         if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i' ||  str.charAt(i)=='o' || str.charAt(i)=='u')
    //          {
    //             count++;
    //         }
    //     }
    //     return count;
    // }

    // static String removeOvwels(String str){
    //     StringBuilder result = new StringBuilder();
    //     if(str == null || str.isEmpty()) {
    //         return str; // Return the original string if it's null or empty
    //     }
    //     for(int i=0; i<str.length();i++){
    //         if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i' ||  str.charAt(i)=='o' || str.charAt(i)=='u') {
    //             continue; // Skip vowels
    //         }else{
    //             result.append(str.charAt(i)); 
    //         }
    //     }
    //     return result.toString();
    // }

    // static String reverseString(String str) {
    //     String reversed = "";
    //     for(int i=str.length()-1;i>=0;i--){
    //         reversed += str.charAt(i);
    //     }
    //     return reversed.toString();
    // }

    // static String palandrom(String str){
    //     int start = 0;
    //     int end = str.length()-1;

    //     while(start < end){
    //         if(str.charAt(start)!=str.charAt(end)){
    //             return "Not a Palindrome";
    //         }
    //         start++;
    //         end--;
    //     }
    //     return "Palindrome";
    // }

    // static String printOnlyAlphabers(String str) {
    //     StringBuilder result = new StringBuilder();
    //     for(int i=0;i<str.length();i++){
    //         if(str.charAt(i) >='a' && str.charAt(i)<='z' || str.charAt(i) >='A' && str.charAt(i)<='Z') {
    //             result.append(str.charAt(i));
    //         }
    //     }
    //     return result.toString();
    // }

    static String capitalizeFirstAndLast(String str){
        // splitting sentence into words
        String[] words = str.split(str);
        String newstr = "";

        for(String word: words){
            int length = word.length();
            String firstchar = word.substring(0,1);
            String restchar = word.substring(1,length-1);
            String lastchar = Character.toString(word.charAt(length-1));
            newstr = newstr + firstchar.toUpperCase()+restchar+ lastchar.toUpperCase()+" ";
        }
        return newstr; // Trim to remove any trailing spaces
    }
}
