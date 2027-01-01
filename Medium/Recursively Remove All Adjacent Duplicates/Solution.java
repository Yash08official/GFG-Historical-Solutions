
import java.util.*;

class Solution {
    public String removeUtil(String s) {
        int n = s.length();

        char[] ch = new char[n];
        int[] cnt = new int[n];
        int[] prev = new int[n];
        int[] next = new int[n];

        boolean[] alive = new boolean[n];
        boolean[] remove = new boolean[n];
        boolean[] touched = new boolean[n];

        ArrayList<Integer> current = new ArrayList<>();

        // Step 1: Build consecutive character groups
        int m = 0;

        for (int i = 0; i < n; ) {
            int j = i + 1;

            while (j < n && s.charAt(j) == s.charAt(i)) {
                j++;
            }

            ch[m] = s.charAt(i);
            cnt[m] = j - i;

            prev[m] = m - 1;
            next[m] = -1;

            if (m > 0) {
                next[m - 1] = m;
            }

            alive[m] = true;

            // Initial duplicate groups
            if (cnt[m] > 1) {
                current.add(m);
            }

            m++;
            i = j;
        }

        int head = 0;

        // Step 2: Process duplicate-removal rounds
        while (!current.isEmpty()) {

            // Mark all groups for removal in this round
            for (int id : current) {
                remove[id] = true;
            }

            ArrayList<Integer> mergedGroups = new ArrayList<>();

            // Remove every marked group
            for (int id : current) {

                int L = prev[id];
                int R = next[id];

                // Unlink current group
                if (L == -1) {
                    head = R;
                } else {
                    next[L] = R;
                }

                if (R != -1) {
                    prev[R] = L;
                }

                alive[id] = false;
                prev[id] = -1;
                next[id] = -1;

                // Merge newly adjacent equal groups
                if (L != -1 && R != -1 &&
                    alive[L] && alive[R] &&
                    !remove[L] && !remove[R] &&
                    ch[L] == ch[R]) {

                    cnt[L] += cnt[R];

                    int after = next[R];

                    next[L] = after;

                    if (after != -1) {
                        prev[after] = L;
                    }

                    alive[R] = false;
                    prev[R] = -1;
                    next[R] = -1;

                    // Schedule this merged group for next round
                    if (!touched[L]) {
                        touched[L] = true;
                        mergedGroups.add(L);
                    }
                }
            }

            // Clear current-round removal marks
            for (int id : current) {
                remove[id] = false;
            }

            // Prepare the next round
            ArrayList<Integer> nextRound = new ArrayList<>();

            for (int id : mergedGroups) {
                touched[id] = false;

                if (alive[id] && cnt[id] > 1) {
                    nextRound.add(id);
                }
            }

            current = nextRound;
        }

        // Step 3: Build the final string
        StringBuilder result = new StringBuilder();

        while (head != -1) {
            result.append(ch[head]);
            head = next[head];
        }

        return result.toString();
    }
}
