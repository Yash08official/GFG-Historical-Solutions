
class Solution {
    public int grayToBinary(int n) {

        int binary = n;

        // XOR with right-shifted values
        while (n > 0) {
            n >>= 1;
            binary ^= n;
        }

        return binary;
    }
}
