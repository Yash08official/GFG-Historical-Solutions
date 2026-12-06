
import java.util.*;

class Solution {
    public void rearrange(int[] arr, int x) {
        Integer[] temp = new Integer[arr.length];

        for (int i = 0; i < arr.length; i++) {
            temp[i] = arr[i];
        }

        Arrays.sort(temp, (a, b) -> {
            return Integer.compare(Math.abs(a - x), Math.abs(b - x));
        });

        for (int i = 0; i < arr.length; i++) {
            arr[i] = temp[i];
        }
    }
}
