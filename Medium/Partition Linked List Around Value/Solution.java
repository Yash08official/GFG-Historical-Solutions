
class Solution {
    public Node partition(Node head, int x) {

        Node lessDummy = new Node(-1);
        Node equalDummy = new Node(-1);
        Node greaterDummy = new Node(-1);

        Node lessTail = lessDummy;
        Node equalTail = equalDummy;
        Node greaterTail = greaterDummy;

        Node curr = head;

        while (curr != null) {

            Node nextNode = curr.next;

            // Detach current node
            curr.next = null;

            if (curr.data < x) {

                lessTail.next = curr;
                lessTail = curr;

            } else if (curr.data == x) {

                equalTail.next = curr;
                equalTail = curr;

            } else {

                greaterTail.next = curr;
                greaterTail = curr;
            }

            curr = nextNode;
        }

        // Connect all three partitions
        lessTail.next = equalDummy.next;

        if (equalTail == equalDummy) {
            lessTail.next = greaterDummy.next;
        } else {
            equalTail.next = greaterDummy.next;
        }

        return lessDummy.next != null
                ? lessDummy.next
                : (equalDummy.next != null
                    ? equalDummy.next
                    : greaterDummy.next);
    }
}
