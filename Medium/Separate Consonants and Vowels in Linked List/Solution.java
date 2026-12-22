
class Solution {
    public Node arrange(Node head) {

        if (head == null || head.next == null) {
            return head;
        }

        Node vowelDummy = new Node('#');
        Node consonantDummy = new Node('#');

        Node vowelTail = vowelDummy;
        Node consonantTail = consonantDummy;

        Node curr = head;

        while (curr != null) {

            Node nextNode = curr.next;

            // Detach current node
            curr.next = null;

            if (curr.data == 'a' || curr.data == 'e' ||
                curr.data == 'i' || curr.data == 'o' ||
                curr.data == 'u') {

                vowelTail.next = curr;
                vowelTail = curr;

            } else {

                consonantTail.next = curr;
                consonantTail = curr;
            }

            curr = nextNode;
        }

        // Connect vowels and consonants
        vowelTail.next = consonantDummy.next;

        // Return vowel list if available, otherwise consonant list
        if (vowelDummy.next != null) {
            return vowelDummy.next;
        }

        return consonantDummy.next;
    }
}
