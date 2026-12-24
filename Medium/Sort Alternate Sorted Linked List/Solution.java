
class Solution {

    public Node sort(Node head) {

        if (head == null || head.next == null) {
            return head;
        }

        // Step 1: Separate alternate nodes
        Node asc = head;
        Node desc = head.next;

        Node descHead = desc;

        while (desc != null && desc.next != null) {

            asc.next = desc.next;
            asc = asc.next;

            desc.next = asc.next;
            desc = desc.next;
        }

        asc.next = null;

        // Step 2: Reverse descending list
        Node prev = null;
        Node curr = descHead;

        while (curr != null) {
            Node nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
        }

        // Step 3: Merge both sorted lists
        return merge(head, prev);
    }

    private Node merge(Node a, Node b) {

        Node dummy = new Node(-1);
        Node tail = dummy;

        while (a != null && b != null) {

            if (a.data <= b.data) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }

            tail = tail.next;
        }

        if (a != null) {
            tail.next = a;
        } else {
            tail.next = b;
        }

        return dummy.next;
    }
}
