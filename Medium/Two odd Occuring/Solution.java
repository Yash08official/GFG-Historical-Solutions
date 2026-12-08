
import java.util.*;

class Solution {
    ArrayList<Integer> twoOddNum(int[] arr) {

        int xor = 0;

        // Step 1: XOR all elements
        for (int num : arr) {
            xor ^= num;
        }

        // Step 2: Find the rightmost set bit
        int bit = xor & -xor;

        int num1 = 0;
        int num2 = 0;

        // Step 3: Divide elements into two groups
        for (int num : arr) {

            if ((num & bit) != 0) {
                num1 ^= num;
            } else {
                num2 ^= num;
            }
        }

        // Step 4: Return in decreasing order
        ArrayList<Integer> result = new ArrayList<>();

        result.add(Math.max(num1, num2));
        result.add(Math.min(num1, num2));

        return result;
    }
}
