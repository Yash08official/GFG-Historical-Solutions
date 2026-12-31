
import java.util.*;

class Solution {
    public ArrayList<Integer> factorial(int n) {
        ArrayList<Integer> digits = new ArrayList<>();

        // Initially factorial = 1
        digits.add(1);

        // Multiply by numbers from 2 to n
        for (int num = 2; num <= n; num++) {
            int carry = 0;

            for (int i = 0; i < digits.size(); i++) {
                int product = digits.get(i) * num + carry;

                digits.set(i, product % 10);

                carry = product / 10;
            }

            // Handle remaining carry
            while (carry > 0) {
                digits.add(carry % 10);
                carry /= 10;
            }
        }

        // Reverse digits to get the correct order
        Collections.reverse(digits);

        return digits;
    }
}
