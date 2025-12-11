package dsa.linkedList;

import java.util.List;


public class CycleQuestion {
    public int lengthOfCycle(ListNode head) {
        ListNode slowp = head;
        ListNode fastp = head;
        int len = 0;
        while (fastp != null && fastp.next != null) {
            slowp = slowp.next;
            fastp = fastp.next.next;
            if (slowp == fastp) {
                ListNode temp = slowp;
                do {
                    temp = temp.next;
                    System.out.print(temp.val + " -> ");
                    len++;
                } while (temp != fastp);
                return len;
            }
        }
        return 0;
    }

    public ListNode detectCycle(ListNode head) {
        ListNode slowp = head;
        ListNode fastp = head;
        int len = 0;
        while (fastp != null && fastp.next != null) {
            slowp = slowp.next;
            fastp = fastp.next.next;
            if (slowp == fastp) {
               len = lengthOfCycle(slowp);
               break;
            }
        }

        if (len == 0) {
            return null;
        }

        // find the start node
        ListNode f = head;
        ListNode s = head;

        while (len>0) {
            s = s.next;
            len--;
        }

        // keep moving both they will meet
        while (f !=s) {
            f= f.next;
            s= s.next;
    
        } 
        return s;
    }

    public boolean isHappy(int n){

        int slowp = n;
        int fastp = n;
        do{
            slowp = findSquare(slowp);
            fastp = findSquare(findSquare(fastp));

        }while(slowp !=fastp);

        if(slowp ==1){
            return true;
        }
        return false;
    }
    private int findSquare(int number){
        int ans = 0;
        while (number > 0) {
            int rem = number%10;
            ans += rem * rem;
            number /=10;
        }
        return ans;
    }


    //
    public ListNode middleNode(ListNode head){

        ListNode s = head;
        ListNode f = head;

        while (f != null && f.next != null) {
            s = s.next;
            f=f.next.next;
        }
        return s;
    }
}

class ListNode {
    int val;
    ListNode next;

    ListNode(int x) {
        val = x;
        next = null;
    }
}

class TestCycle {
    public static void main(String[] args) {
        ListNode head = new ListNode(1);

        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        // Creating a cycle: node 5 → node 3
        head.next.next.next.next.next = head.next.next;

        CycleQuestion cq = new CycleQuestion();
        System.out.println("Cycle length: " + cq.lengthOfCycle(head));
    }
}
