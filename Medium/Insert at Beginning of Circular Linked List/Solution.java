
class Solution {
    public Node insertAtBeginning(Node tail, int key) {

        Node newNode = new Node(key);

        // Case 1: Empty circular linked list
        if (tail == null) {
            newNode.next = newNode;
            return newNode;
        }

        // New node points to current head
        newNode.next = tail.next;

        // Tail points to new node
        tail.next = newNode;

        return tail;
    }
}
