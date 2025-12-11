package Collections.list;
import java.util.ArrayList;
import java.util.Scanner;
public class arraylistDemo {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("apple");

        try (Scanner sc = new Scanner(System.in)) {
            for(int i=0;i<5;i++){
                System.out.println("Enter hte name");
                String name = sc.nextLine();
                list.add(name);
            }
        }
        ;
        System.out.println("The names are:");
        for(String name : list){
            System.out.println(name);
        }
    }
}
