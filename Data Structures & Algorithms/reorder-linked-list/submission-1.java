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

    ListNode getMid(ListNode head){
        ListNode slow = head;
        ListNode fast = head.next;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        } 
        return slow;
    }

    ListNode reverseLL(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        ListNode next;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public void reorderList(ListNode head) {
        if(head == null || head.next == null){
            return ;
        }

        ListNode mid = getMid(head);
        ListNode right = mid.next;
            mid.next = null;

            ListNode rightHead = reverseLL(right);
            ListNode leftHead = head;

            ListNode ans = new ListNode(-1);
            ListNode temp = ans;
            while(leftHead != null || rightHead != null){

                if(leftHead != null){
                    temp.next = leftHead;
                    leftHead = leftHead.next;
                    temp = temp.next;

                }
                if(rightHead != null){
                    temp.next = rightHead;
                    rightHead = rightHead.next;
                    temp = temp.next;
                }
            }
            temp.next = null;
    }
}
