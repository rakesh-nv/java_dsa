package bitwiseOperators;

import java.util.ArrayList;
import java.util.List;

public class andOp {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        int c = 5 & 4;
        System.out.println(c);
        System.out.println(Integer.toBinaryString(c));
        
    }
}


