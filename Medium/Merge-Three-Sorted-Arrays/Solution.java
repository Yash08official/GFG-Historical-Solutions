
import java.util.*;

class Solution {
    public ArrayList<Integer> mergeThree(int[] a, int[] b, int[] c) {
        ArrayList<Integer> result = new ArrayList<>();

        int i = 0, j = 0, k = 0;

        while (i < a.length || j < b.length || k < c.length) {

            int x = (i < a.length) ? a[i] : Integer.MAX_VALUE;
            int y = (j < b.length) ? b[j] : Integer.MAX_VALUE;
            int z = (k < c.length) ? c[k] : Integer.MAX_VALUE;

            if (x <= y && x <= z) {
                result.add(x);
                i++;
            }
            else if (y <= x && y <= z) {
                result.add(y);
                j++;
            }
            else {
                result.add(z);
                k++;
            }
        }

        return result;
    }
}
