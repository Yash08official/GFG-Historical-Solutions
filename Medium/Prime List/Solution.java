
class Solution {

    Node primeList(Node head) {

        Node curr = head;

        while (curr != null) {
            curr.data = nearestPrime(curr.data);
            curr = curr.next;
        }

        return head;
    }

    private int nearestPrime(int n) {

        // If number itself is prime, keep it
        if (isPrime(n)) {
            return n;
        }

        int lower = n - 1;
        int upper = n + 1;

        while (true) {

            // Check smaller prime first
            if (isPrime(lower)) {
                return lower;
            }

            if (isPrime(upper)) {
                return upper;
            }

            lower--;
            upper++;
        }
    }

    private boolean isPrime(int n) {

        if (n < 2) {
            return false;
        }

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}
