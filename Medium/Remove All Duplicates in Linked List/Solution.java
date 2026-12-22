
class Solution {
    public Node removeDuplicates(Node head) {

        Node dummy = new Node(-1);
        dummy.next = head;

        Node curr = dummy;

        while (curr.next != null) {

            // Check whether duplicate exists
            if (curr.next.next != null &&
                curr.next.data == curr.next.next.data) {

                int duplicateValue = curr.next.data;

                // Skip all occurrences of this value
                while (curr.next != null &&
                       curr.next.data == duplicateValue) {

                    curr.next = curr.next.next;
                }

            } else {

                curr = curr.next;
            }
        }

        return dummy.next;
    }
}
