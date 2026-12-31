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
        if(head == null || head.next == null){
            return null;
        }

        ListNode temp = head;
        int size = 0;
        while(temp != null){
            temp = temp.next;
            size++;
        }

        ListNode ans = new ListNode(-1);
        ans.next = head;
        ListNode dum = ans;
        for(int i=0; i<size-n; i++){
            dum = dum.next;
            }
            dum.next = dum.next.next;
        return ans.next;

    }
}
