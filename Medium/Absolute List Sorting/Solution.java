
class Solution {
    public Node sortList(Node head) {

        if (head == null || head.next == null) {
            return head;
        }

        Node curr = head;

        while (curr.next != null) {

            if (curr.next.data < 0) {

                Node temp = curr.next;

                // Remove negative node from current position
                curr.next = temp.next;

                // Move it to the beginning
                temp.next = head;
                head = temp;

            } else {

                curr = curr.next;
            }
        }

        return head;
    }
}
