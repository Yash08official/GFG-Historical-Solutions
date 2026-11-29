import java.util.*;

class Solution {
    public ArrayList<Node> findAnagrams(Node head, String str) {

        ArrayList<Node> result = new ArrayList<>();

        int m = str.length();

        int[] required = new int[26];
        int[] window = new int[26];

        for (char ch : str.toCharArray()) {
            required[ch - 'a']++;
        }

        Queue<Node> queue = new LinkedList<>();

        Node current = head;

        while (current != null) {

            queue.add(current);
            window[current.data - 'a']++;

            if (queue.size() == m) {

                if (Arrays.equals(window, required)) {

                    // Create a separate linked list
                    Node newHead = null;
                    Node tail = null;

                    for (Node node : queue) {

                        Node newNode = new Node(node.data);

                        if (newHead == null) {
                            newHead = newNode;
                            tail = newNode;
                        } else {
                            tail.next = newNode;
                            tail = newNode;
                        }
                    }

                    result.add(newHead);

                    // Clear the window to avoid overlapping
                    queue.clear();
                    Arrays.fill(window, 0);

                } else {

                    // Remove the leftmost character
                    Node removed = queue.poll();
                    window[removed.data - 'a']--;
                }
            }

            current = current.next;
        }

        return result;
    }
}
