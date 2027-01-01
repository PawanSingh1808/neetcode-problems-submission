/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head == null){
            return null;
        }

        Node first = head;
        while(first != null){
            Node second = new Node(first.val);
            second.next = first.next;
            first.next = second;
            first = second.next;
        }

        first = head;
        while(first != null){
            if(first.random != null){
                first.next.random = first.random.next;
            }
            first = first.next.next;
        }

        Node newNode = head.next;
        first = head;
        while(first != null){
            Node second = first.next;
            first.next = second.next;
            if(second.next != null){
                second.next = second.next.next;
            }
            first = first.next;
        }
        return newNode;
    }
}
