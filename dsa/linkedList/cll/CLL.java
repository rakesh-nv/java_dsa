package dsa.linkedList.cll;

public class CLL {

    private Node head;
    private Node tail;
     int size = 0;

    public void insertFirst(int val) {
        Node node = new Node(val);
        if (head == null) {
            head = node;
            tail = node;
            return;
        }
        tail.next = node;
        node.next = head;
        tail = node;
        size++;
    }
    void size(){
        System.out.println(size);
    }

    public void delete(int val){
        Node node = head;
        if(node == null){
            System.out.println("no eleents");
            return;
        }
        if(val == node.val){
            head = node.next;
            tail.next = head;
            return;
        }
        do {
            Node n = node.next;
            if(n.val == val){
                node.next = n.next;
                break;
            }
            node = node.next;
        } while (node!=head);
        size--;
    }

    public void display() {
        Node node = head;

        if(head == tail){
        System.out.print(node.val + " -> ");
        System.out.println("End");
        return;
        }

        if (head != null) {
            do {
                System.out.print(node.val + " -> ");
                node = node.next;
            } while (node != head);
        }
        System.out.println("End");
    }


    public class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }
}
