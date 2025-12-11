package dsa.linkedList.sll;

public class LL {

    private Node head;
    private Node tail;
    private int size;

    public LL() {
        this.size = 0;
    }

    void insertFirst(int val) {
        Node node = new Node(val);
        node.next = head;
        head = node;

        if (tail == null) {
            tail = head;
        }
        size += 1;
    }

    // insert using recurshanl̥
    void insertRec(int val, int index) {
        head = insertRec(val, index, head);
    }

    private Node insertRec(int val, int index, Node node) {
        if (index == 0) {
            size++;
            return new Node(val, node);
        }

        node.next = insertRec(val, index--, node.next);
        return node;
    }

    void insertAt(int val, int index) {
        if (index == 0) {
            insertFirst(val);
            return;
        }
        if (index == size) {
            insertLast(val);
        }
        Node temp = head;
        for (int i = 1; i < index; i++) {
            temp = temp.next;
        }
        Node node = new Node(val, temp.next);
        temp.next = node;
        size++;
    }

    int deleteAt(int index) {
        if (index == 0) {
            size--;
            return deleteFirst();
        }
        if (index == size - 1) {
            size--;
            return deleteLast();
        }
        Node prev = getNode(index - 1);
        int val = prev.next.value;
        prev.next = prev.next.next;
        size--;
        return val;
    }

    int deleteFirst() {
        int val = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return val;
    }

    public int deleteLast() {
        if (size <= 1) {
            size--;
            return deleteFirst();
        }
        Node secondLast = getNode(size - 2);
        int val = tail.value;
        tail = secondLast;
        tail.next = null;
        size--;
        return val;
    }

    void display() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("End");
    }

    void insertLast(int val) {
        if (tail == null) {
            insertFirst(val);
            return;
        }
        Node node = new Node(val);
        tail.next = node;
        tail = node;
        size++;
    }

    Node getNode(int index) {
        Node node = head;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
    }

    Node find(int value) {
        Node node = head;
        while (node != null) {
            if (node.value == value) {
                return node;
            }
            node = node.next;
        }
        return null;
    }


    ///////////  murg sort  ////////////////////////

    public void murgSort() {
        head = sortList(head);
        // reset tail after sorting
        Node temp = head;
        while (temp != null && temp.next != null) {
            temp = temp.next;
        }
        tail = temp;
    }

    public Node sortList(Node head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node mid = getMid(head);
        Node rightHead = mid.next;
        mid.next = null; // split the list

        Node left = sortList(head);
        Node right = sortList(rightHead);

        return merge(left, right);
    }

    Node merge(Node list1, Node list2) {
        Node dummyHead = new Node();
        Node tail = dummyHead;

        while (list1 != null && list2 != null) {
            if (list1.value < list2.value) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }

        if (list1 != null) {
            tail.next = list1;
        } else {
            tail.next = list2;
        }
        return dummyHead.next;
    }

    public Node getMid(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow; // slow will be the mid (previous to right half)
    }



    ////////////////////// bubble sort/////////////////////////
    
    void BubbleSort(){
        BubbleSort(size-1,0);
    }

    private void BubbleSort(int row, int col){
        if(row == 0){
            return;
        }
        if(col < row){
            Node first = getNode(col);
        }

    }



    //////////////////// reverse LiskedList ///////////////////


    private class Node {
        private int value;
        private Node next;

        Node() {

        }

        Node(int value) {
            this.value = value;
        }

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }

    }
}
