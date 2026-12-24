
class Solution {
    Node divide(Node head) {

        Node evenDummy = new Node(-1);
        Node oddDummy = new Node(-1);

        Node evenTail = evenDummy;
        Node oddTail = oddDummy;

        Node curr = head;

        while (curr != null) {

            Node nextNode = curr.next;

            // Detach current node
            curr.next = null;

            if (curr.data % 2 == 0) {

                evenTail.next = curr;
                evenTail = curr;

            } else {

                oddTail.next = curr;
                oddTail = curr;
            }

            curr = nextNode;
        }

        // Connect even list with odd list
        evenTail.next = oddDummy.next;

        // Return even list if available, otherwise odd list
        if (evenDummy.next != null) {
            return evenDummy.next;
        }

        return oddDummy.next;
    }
}
