package org.example.pointers;

public class RotateList {
    public static void main(String[] args){
        ListNode listNode = new ListNode();
        ListNode head = listNode;
        int k = 4;
        int[] arr = new int[]{0,1,2};
        for (int j : arr) {
            listNode.next = new ListNode(j);
            listNode = listNode.next;
        }
        head = head.next;
        ListNode dummy = head;
        int count = 0;
        while (head != null){
            count ++;
            head = head.next;
        }
        head = dummy;
        k = count >= k ? k : k % count ;
        ListNode prev = head;
        ListNode last = null;
        count = 0;
        while (head != null){
            if (count>k){
                prev = prev.next;
            }
            count++;
            if (head.next == null)
                last = head;
            head = head.next;

        }
        last.next = dummy;
        head = prev.next;
        prev.next = null;

        while (head != null){
            System.out.println("Value.." + head.val);
            head = head.next;
        }
    }
}
