
class Solution {
    public Node swapKth(Node head, int k) {

        int n = 0;
        Node temp = head;

        // Calculate length
        while (temp != null) {
            n++;
            temp = temp.next;
        }

        // Invalid k
        if (k > n) {
            return head;
        }

        // Same node
        if (2 * k - 1 == n) {
            return head;
        }

        // Find kth node from beginning
        Node prev1 = null;
        Node curr1 = head;

        for (int i = 1; i < k; i++) {
            prev1 = curr1;
            curr1 = curr1.next;
        }

        // Find kth node from end
        Node prev2 = null;
        Node curr2 = head;

        for (int i = 1; i < n - k + 1; i++) {
            prev2 = curr2;
            curr2 = curr2.next;
        }

        // Adjust previous nodes
        if (prev1 != null) {
            prev1.next = curr2;
        } else {
            head = curr2;
        }

        if (prev2 != null) {
            prev2.next = curr1;
        } else {
            head = curr1;
        }

        // Swap next pointers
        Node nextTemp = curr1.next;
        curr1.next = curr2.next;
        curr2.next = nextTemp;

        return head;
    }
}
