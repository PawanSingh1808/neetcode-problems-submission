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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        int idx = 0;
        ArrayList<Integer> al = new ArrayList<>();

       while(list1 != null){
            al.add(list1.val);
            list1 = list1.next;
       } 

       while(list2 != null){
        al.add(list2.val);
        list2 = list2.next;
       }
       
       if(al.isEmpty()){
        return null;
       }
        Collections.sort(al);

      ListNode head = new ListNode(al.get(0));
        ListNode newNode = head;       
        int i = 1;
        while (i < al.size()) {
            newNode.next = new ListNode(al.get(i++));
            newNode = newNode.next;
        }

        return head;
    }
}