
import java.util.*;

class Solution {
    public ArrayList<String> generateGrayCodes(int n) {

        ArrayList<String> result = new ArrayList<>();

        int total = 1 << n;

        for (int i = 0; i < total; i++) {

            // Generate Gray code
            int gray = i ^ (i >> 1);

            // Convert to n-bit binary string
            String binary = Integer.toBinaryString(gray);

            // Add leading zeros
            while (binary.length() < n) {
                binary = "0" + binary;
            }

            result.add(binary);
        }

        return result;
    }
}
