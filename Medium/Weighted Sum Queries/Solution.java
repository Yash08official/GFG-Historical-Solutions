
import java.util.*;

class Solution {
    public ArrayList<Integer> findQuery(int[] arr, int[][] queries) {

        int n = arr.length;
        long MOD = 1000000007L;

        long[] p0 = new long[n + 1];
        long[] p1 = new long[n + 1];
        long[] p2 = new long[n + 1];

        for (int i = 1; i <= n; i++) {

            long val = arr[i - 1];

            p0[i] = (p0[i - 1] + val) % MOD;
            p1[i] = (p1[i - 1] + i * val) % MOD;
            p2[i] = (p2[i - 1] + (long) i * i * val) % MOD;
        }

        ArrayList<Integer> result = new ArrayList<>();

        for (int[] query : queries) {

            int l = query[0];
            int r = query[1];

            long sum0 = (p0[r] - p0[l - 1] + MOD) % MOD;
            long sum1 = (p1[r] - p1[l - 1] + MOD) % MOD;
            long sum2 = (p2[r] - p2[l - 1] + MOD) % MOD;

            long x = l - 1L;

            long ans = sum2;

            ans = (ans - (2 * x % MOD) * sum1 % MOD + MOD) % MOD;

            ans = (ans + (x * x % MOD) * sum0 % MOD) % MOD;

            result.add((int) ans);
        }

        return result;
    }
}
