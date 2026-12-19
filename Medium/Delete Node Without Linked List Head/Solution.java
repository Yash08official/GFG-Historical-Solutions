
class Solution {
    public void deleteNode(Node x) {

        // Copy next node's data
        x.data = x.next.data;

        // Skip the next node
        x.next = x.next.next;
    }
}
