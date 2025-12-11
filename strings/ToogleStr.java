package strings;

public class ToogleStr {
  public static void main(String[] args) {
        String str = "Hello World";
        System.out.println(toggleCase(str));
    }
    
    static String toggleCase(String str){
        StringBuilder toggleStr = new StringBuilder();

        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(Character.isUpperCase(ch)){
                toggleStr.append(Character.toLowerCase(ch));
            } else if(Character.isLowerCase(ch)){
                toggleStr.append(Character.toUpperCase(ch));
            } else {
                toggleStr.append(ch);
            }
        }
        return toggleStr.toString();
    }
}

