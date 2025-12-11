import java.util.ArrayList;

public class Oparators {
    public static void main(String[] args) {
        System.out.println('a'+'b');
        System.out.println("a"+"b");
        System.out.println((char)('a'+3));
        System.out.println("a"+1); // integer will be converted to integer that will call toString()

        System.out.println("rakesh"+ new ArrayList<>());

        System.out.println(new Integer(56)+""+new ArrayList<>());
    }
}
