
import java.util.*;

class Solution {
    public int equal012(String s) {
        HashMap<Long, Integer> map = new HashMap<>();

        int count0 = 0;
        int count1 = 0;
        int count2 = 0;

        long answer = 0;

        int n = s.length();

        // Initial prefix: all counts are zero
        map.put(encode(0, 0, n), 1);

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (ch == '0') {
                count0++;
            } else if (ch == '1') {
                count1++;
            } else {
                count2++;
            }

            int diff1 = count0 - count1;
            int diff2 = count1 - count2;

            long key = encode(diff1, diff2, n);

            int frequency = map.getOrDefault(key, 0);

            answer += frequency;

            map.put(key, frequency + 1);
        }

        return (int) answer;
    }

    private long encode(int diff1, int diff2, int n) {
        return ((long) (diff1 + n) << 32)
                | ((diff2 + n) & 0xffffffffL);
    }
}
