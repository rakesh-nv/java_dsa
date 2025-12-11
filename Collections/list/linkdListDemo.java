package Collections.list;

import java.util.LinkedList;

public class linkdListDemo {

    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        list.add("rakesh");
        list.addFirst("pavan");
        list.addLast("naveen");
        System.out.println(list);

        list.remove();
        System.out.println(list);

        list.removeFirst();
        System.out.println(list);

        list.add("kiran");
        list.addFirst("kumar");
        list.addLast("nikhil");
        System.out.println(list);
    }
}
