
class Solution {
    public Node sortedInsert(Node head, int data) {

        Node newNode = new Node(data);

        // Case 1: Empty list
        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }

        Node curr = head;

        // Case 2: Insert before the current head
        if (data <= head.data) {

            while (curr.next != head) {
                curr = curr.next;
            }

            curr.next = newNode;
            newNode.next = head;

            return newNode;
        }

        // Case 3: Insert in the middle or at the end
        while (curr.next != head &&
               curr.next.data < data) {

            curr = curr.next;
        }

        newNode.next = curr.next;
        curr.next = newNode;

        return head;
    }
}
