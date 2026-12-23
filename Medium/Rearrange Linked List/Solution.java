
class Solution {
    public void rearrangeEvenOdd(Node head) {

        if (head == null || head.next == null) {
            return;
        }

        Node odd = head;
        Node even = head.next;

        Node evenHead = even;

        while (even != null && even.next != null) {

            // Connect next odd-positioned node
            odd.next = even.next;
            odd = odd.next;

            // Connect next even-positioned node
            even.next = odd.next;
            even = even.next;
        }

        // Connect odd list with even list
        odd.next = evenHead;
    }
}
