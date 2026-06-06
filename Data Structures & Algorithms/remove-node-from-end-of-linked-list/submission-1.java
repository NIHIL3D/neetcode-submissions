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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int c = 1;
        ListNode tail = head, prev = null;

        while(tail != null){
            ListNode next = tail.next;
            tail.next = prev;
            prev = tail;
            tail = next;
        }
        tail = prev;
        ListNode prevrev = null;
        ListNode currentrev = tail;
        ListNode nextrev = tail.next;
        while(c < n){
            prevrev = currentrev;
            currentrev = nextrev;
            nextrev = currentrev.next;
            c++;
        }
        if(prevrev!=null) prevrev.next = nextrev;
        else tail = nextrev;

        prev = null;
        head = tail;
        while(head != null){
            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }

        return prev;
    }
}
