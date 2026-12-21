
class Solution {
    public Node modifyTheList(Node head) {

        if (head == null) {
            return head;
        }

        // Step 1: Count nodes
        int n = 0;
        Node curr = head;

        while (curr != null) {
            n++;
            curr = curr.next;
        }

        // Step 2: Store original values
        int[] arr = new int[n];

        curr = head;
        int index = 0;

        while (curr != null) {
            arr[index++] = curr.data;
            curr = curr.next;
        }

        // Step 3: Modify paired nodes
        curr = head;

        for (int i = 0; i < n / 2; i++) {

            int firstValue = arr[i];
            int lastValue = arr[n - 1 - i];

            curr.data = lastValue - firstValue;

            curr = curr.next;
        }

        // Step 4: Update second half
        curr = head;

        for (int i = 0; i < n / 2; i++) {
            curr = curr.next;
        }

        for (int i = n / 2; i < n; i++) {
            curr.data = arr[n - 1 - i];
            curr = curr.next;
        }

        return head;
    }
}
