
class Solution {
    public int countTriplets(Node head, int x) {

        ArrayList<Integer> arr = new ArrayList<>();

        // Step 1: Convert linked list into array
        Node curr = head;

        while (curr != null) {
            arr.add(curr.data);
            curr = curr.next;
        }

        int n = arr.size();
        int count = 0;

        // Step 2: Fix the first element
        for (int i = 0; i < n - 2; i++) {

            int left = i + 1;
            int right = n - 1;

            // Step 3: Two-pointer approach
            while (left < right) {

                int sum = arr.get(i) + arr.get(left) + arr.get(right);

                if (sum == x) {
                    count++;
                    left++;
                    right--;
                }
                else if (sum > x) {
                    left++;
                }
                else {
                    right--;
                }
            }
        }

        return count;
    }
}
