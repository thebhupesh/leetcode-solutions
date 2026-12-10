/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode swapPairs(ListNode head) {
        if(head == null || head.next == null) return head;

        ListNode res = head.next;
        
        ListNode ptr1 = head;
        ListNode ptr2 = head.next;
        ListNode prev = null;

        while(ptr1 != null && ptr2 != null) {
            ListNode temp = ptr2.next;

            ptr2.next = ptr1;
            ptr1.next = temp;

            if(prev != null) prev.next = ptr2;

            prev = ptr1;
            ptr1 = temp;
            if(ptr1 != null) ptr2 = temp.next;
        }

        return res;
    }
}