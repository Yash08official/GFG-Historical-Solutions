
class Solution {

    public Node quickSort(Node head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node tail = head;

        // Find the last node
        while (tail.next != null) {
            tail = tail.next;
        }

        quickSortUtil(head, tail);

        return head;
    }

    private void quickSortUtil(Node low, Node high) {

        if (low == null || high == null ||
            low == high || low == high.next) {
            return;
        }

        // Partition and get pivot position
        Node pivot = partition(low, high);

        // Sort left part
        quickSortUtil(low, pivot.prev);

        // Sort right part
        quickSortUtil(pivot.next, high);
    }

    private Node partition(Node low, Node high) {

        int pivotValue = high.data;

        Node i = low.prev;

        for (Node j = low; j != high; j = j.next) {

            if (j.data <= pivotValue) {

                i = (i == null) ? low : i.next;

                // Swap data
                int temp = i.data;
                i.data = j.data;
                j.data = temp;
            }
        }

        i = (i == null) ? low : i.next;

        // Place pivot in correct position
        int temp = i.data;
        i.data = high.data;
        high.data = temp;

        return i;
    }
}
