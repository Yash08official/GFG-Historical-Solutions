
import java.util.*;

class Solution {

    static final long MOD1 = 1000000007L;
    static final long MOD2 = 1000000009L;
    static final long BASE = 911382323L;

    static class Key {
        int len;
        int pos;
        long h1, h2;

        Key(int len, int pos, long h1, long h2) {
            this.len = len;
            this.pos = pos;
            this.h1 = h1;
            this.h2 = h2;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Key)) return false;

            Key other = (Key) obj;

            return len == other.len &&
                   pos == other.pos &&
                   h1 == other.h1 &&
                   h2 == other.h2;
        }

        @Override
        public int hashCode() {
            return Objects.hash(len, pos, h1, h2);
        }
    }

    static class Group {
        int total = 0;
        int[] freq = new int[26];
    }

    public int countPairs(String[] arr) {
        HashMap<Key, Group> map = new HashMap<>();

        long answer = 0;

        for (String s : arr) {
            int n = s.length();

            long[] pow1 = new long[n + 1];
            long[] pow2 = new long[n + 1];

            long[] pre1 = new long[n + 1];
            long[] pre2 = new long[n + 1];

            long[] suf1 = new long[n + 1];
            long[] suf2 = new long[n + 1];

            pow1[0] = 1;
            pow2[0] = 1;

            // Calculate powers
            for (int i = 1; i <= n; i++) {
                pow1[i] = (pow1[i - 1] * BASE) % MOD1;
                pow2[i] = (pow2[i - 1] * BASE) % MOD2;
            }

            // Calculate prefix hashes
            for (int i = 0; i < n; i++) {
                int ch = s.charAt(i) - 'a' + 1;

                pre1[i + 1] =
                    (pre1[i] * BASE + ch) % MOD1;

                pre2[i + 1] =
                    (pre2[i] * BASE + ch) % MOD2;
            }

            // Calculate suffix hashes
            for (int i = n - 1; i >= 0; i--) {
                int ch = s.charAt(i) - 'a' + 1;

                suf1[i] =
                    (ch * pow1[n - 1 - i] + suf1[i + 1]) % MOD1;

                suf2[i] =
                    (ch * pow2[n - 1 - i] + suf2[i + 1]) % MOD2;
            }

            // Try removing each character position
            for (int i = 0; i < n; i++) {
                int suffixLength = n - i - 1;

                long h1 =
                    (pre1[i] * pow1[suffixLength] + suf1[i + 1]) % MOD1;

                long h2 =
                    (pre2[i] * pow2[suffixLength] + suf2[i + 1]) % MOD2;

                Key key = new Key(n, i, h1, h2);

                Group group = map.get(key);

                if (group == null) {
                    group = new Group();
                    map.put(key, group);
                }

                int ch = s.charAt(i) - 'a';

                // Count previous strings with a different character here
                answer += group.total - group.freq[ch];

                group.freq[ch]++;
                group.total++;
            }
        }

        return (int) answer;
    }
}
