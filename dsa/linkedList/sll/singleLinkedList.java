package dsa.linkedList.sll;

public class singleLinkedList {

    public static void main(String[] args) {
        LL list = new LL();
        list.insertFirst(10);
        list.insertRec(1, 0);
        list.insertAt(3, 2);
        list.insertAt(3, 0);
        list.display();
        list.murgSort();
        list.display();
        
    }
}
