package dsa.Linearsearch;

public class searchInStrings {
    public static void main(String[] args) {

        String name = "rakesh";
        char target = 'k';

        System.out.println(search(name,target));

    }

    static int search(String str,char target){

        if(str.length()==0){
            return -1;
        }

        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==target){
                return i;
            }
        }

        return -1;
    }
}
