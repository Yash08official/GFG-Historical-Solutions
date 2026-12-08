
class Solution {
    public int findWinner(int[] arr) {

        int xor = 0;

        // Calculate XOR of all elements
        for (int num : arr) {
            xor ^= num;
        }

        // Special condition
        if (xor == 0) {
            return 1;
        }

        // Check array length parity
        if (arr.length % 2 == 0) {
            return 1;
        }

        return 2;
    }
}
