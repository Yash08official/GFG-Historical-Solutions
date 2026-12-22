
class Solution {
    public Node addPolynomial(Node head1, Node head2) {

        Node dummy = new Node(0, 0);
        Node tail = dummy;

        while (head1 != null && head2 != null) {

            int coeff;
            int pow;

            if (head1.pow == head2.pow) {

                coeff = head1.coeff + head2.coeff;
                pow = head1.pow;

                head1 = head1.next;
                head2 = head2.next;

            } else if (head1.pow > head2.pow) {

                coeff = head1.coeff;
                pow = head1.pow;

                head1 = head1.next;

            } else {

                coeff = head2.coeff;
                pow = head2.pow;

                head2 = head2.next;
            }

            // Skip terms having zero coefficient
            if (coeff != 0) {
                tail.next = new Node(coeff, pow);
                tail = tail.next;
            }
        }

        // Process remaining terms of first list
        while (head1 != null) {

            if (head1.coeff != 0) {
                tail.next = new Node(head1.coeff, head1.pow);
                tail = tail.next;
            }

            head1 = head1.next;
        }

        // Process remaining terms of second list
        while (head2 != null) {

            if (head2.coeff != 0) {
                tail.next = new Node(head2.coeff, head2.pow);
                tail = tail.next;
            }

            head2 = head2.next;
        }

        return dummy.next;
    }
}
