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
    ListNode getMid(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    ListNode reverseLL(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        ListNode next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public void reorderList(ListNode head) {
        if (head == null || head.next == null) {
            return;
        }

        // 1. Find middle and split into two halves
        ListNode mid = getMid(head);
        ListNode rightHead = mid.next;
        mid.next = null; // Cut the list into two halves

        // 2. Reverse the second half
        ListNode rev = reverseLL(rightHead);

        // 3. Merge the two halves alternatingly
        ListNode left = head;
        while (left != null && rev != null) {
            ListNode nextLeft = left.next;
            ListNode nextRev = rev.next;

            left.next = rev;
            rev.next = nextLeft;

            left = nextLeft;
            rev = nextRev;
        }
    }
}

