/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        if(head == null) {
            return null;
        }

        flattenDFS(head);

        return head;
    }

    public Node flattenDFS(Node head) {

        Node curr = head;
        Node tail = head;

        while(curr != null) {

            Node next = curr.next;

            if(curr.child != null) {

                Node childHead = curr.child;

                Node childTail = flattenDFS(childHead);

                curr.next = childHead;
                childHead.prev = curr;

                curr.child = null;

                if(next != null) {

                    childTail.next = next;
                    next.prev = childTail;
                }

                tail = childTail;

            } else {

                tail = curr;
            }

            curr = next;
        }

        return tail;
    }
}