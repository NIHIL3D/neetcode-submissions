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
        ListNode l = new ListNode();
        ListNode helper = l;
        helperFun(l1, l2, 0, helper);
        return l.next;
    }

    private void helperFun(ListNode l1, ListNode l2, int remaining, ListNode helper) {
        int sum = remaining;
        if(l1 != null) sum += l1.val;
        if(l2 != null) sum += l2.val;
        if(l1 == null && l2 == null) {
            if(sum == 0)
            return;
            helper.next = new ListNode(sum % 10);
            return;
        };
        helper.next = new ListNode(sum % 10);
        helperFun(l1 != null ? l1.next : null, l2 != null ? l2.next : null, sum / 10, helper.next);


    }
}
