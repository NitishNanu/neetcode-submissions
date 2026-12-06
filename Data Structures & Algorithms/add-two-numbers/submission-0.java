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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        if(l1 == null) return l2;
        if(l2 == null) return l1;

        // l1 = reverse(l1);
        // l2 = reverse(l2);

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        int carry = 0;
        int val1=0, val2=0;
        while(l1!=null || l2!=null || carry>0){
            if(l1 == null) val1=0;
            else val1 = l1.val;

            if(l2 == null) val2=0;
            else val2 = l2.val;

            int sum = val1+val2+carry;
            int digit = sum%10;
            carry = sum/10;

            tail.next = new ListNode(digit);
            if(l1!=null) l1=l1.next;
            if(l2!=null) l2=l2.next;
            tail = tail.next;
        }
                
        // return reverse(dummy.next);
        return dummy.next;
    }

    public ListNode reverse(ListNode curr){
        ListNode prev = null;
        while(curr!=null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
