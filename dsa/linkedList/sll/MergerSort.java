package dsa.linkedList.sll;

public class MergerSort {

      public ListNode sortList(ListNode head) {
        if (head == null && head.next == null) {
            return head;
        }
        ListNode mid = getMid(head);
        ListNode left = sortList(head);
        ListNode right = sortList(mid);
        return merge(left, right);
    }


    ListNode merge(ListNode list1 , ListNode list2){
        ListNode dummyHead = new ListNode();
        ListNode tail = dummyHead;

        while (list1 !=null && list2 !=null) {
            if(list1.val < list1.val){
                tail.next = list1;
                list1 = list1.next;
            }else{
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }
        if(list1 != null){
            tail.next = list1;
        }else{
            tail.next = list2;
        }
        return dummyHead.next;
    }


     public ListNode getMid(ListNode head){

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

    ListNode() {
        val = val;
        next = next;
    }
}

