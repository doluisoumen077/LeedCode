package org.example.pointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RemoveNthNode {
    public static void main(String[] args) {
        ListNode head = new ListNode();
        ListNode dummy = head;
        int[] input = new int[]{1,2};
        int n = 1;
        for (int i = 0; i < input.length; i++){
            head.next = new ListNode(input[i]);
            head = head.next;
        }

        head = dummy.next;
        dummy = dummy.next;
        int flag = 1;
        ListNode todelete = head;
        ListNode prev = head;
        while(head != null){
            if(flag>n){
                prev = todelete;
                todelete = todelete.next;
            }
            head = head.next;
            flag++;
        }
        if(prev != todelete )
            prev.next = todelete.next;
        else {
            dummy = dummy.next;
            todelete.next = null;
        }
        while (dummy != null){
            System.out.println("Value.." + dummy.val);
            dummy = dummy.next;
        }


    }

}


class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

