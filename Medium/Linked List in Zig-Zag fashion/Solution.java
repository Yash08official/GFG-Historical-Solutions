
class Solution {
    public Node zigZag(Node head) {

        if (head == null || head.next == null) {
            return head;
        }

        Node curr = head;
        boolean less = true;

        while (curr.next != null) {

            if (less) {

                // Expected: curr.data <= curr.next.data
                if (curr.data > curr.next.data) {
                    int temp = curr.data;
                    curr.data = curr.next.data;
                    curr.next.data = temp;
                }

            } else {

                // Expected: curr.data >= curr.next.data
                if (curr.data < curr.next.data) {
                    int temp = curr.data;
                    curr.data = curr.next.data;
                    curr.next.data = temp;
                }
            }

            // Move to the next adjacent pair
            curr = curr.next;

            // Change expected relationship
            less = !less;
        }

        return head;
    }
}
