
import java.util.*;

class Solution {
    static List<Integer> v = new ArrayList<>();

    public void precompute() {

        v.clear();

        for (int i = 0; i <= 30; i++) {
            for (int j = i + 1; j <= 30; j++) {
                for (int k = j + 1; k <= 30; k++) {

                    long num = (1L << i) | (1L << j) | (1L << k);

                    if (num <= 1000000000L) {
                        v.add((int) num);
                    }
                }
            }
        }

        Collections.sort(v);
    }

    public int solve(int l, int r) {

        int left = lowerBound(l);
        int right = upperBound(r);

        return right - left;
    }

    private int lowerBound(int target) {
        int low = 0, high = v.size();

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (v.get(mid) < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    private int upperBound(int target) {
        int low = 0, high = v.size();

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (v.get(mid) <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}
