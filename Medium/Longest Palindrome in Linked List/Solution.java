
class Solution {
    public static int maxPalindrome(Node head) {

        int maxLength = 1;
        Node prev = null;
        Node curr = head;

        while (curr != null) {

            Node nextNode = curr.next;

            // Reverse the link to the previous node
            curr.next = prev;

            // Check odd-length palindrome
            int odd = 2 * count(prev, nextNode) + 1;

            // Check even-length palindrome
            int even = 2 * count(curr, nextNode);

            maxLength = Math.max(maxLength,
                        Math.max(odd, even));

            prev = curr;
            curr = nextNode;
        }

        return maxLength;
    }

    private static int count(Node left, Node right) {

        int length = 0;

        while (left != null && right != null &&
               left.data == right.data) {

            length++;
            left = left.next;
            right = right.next;
        }

        return length;
    }
}
