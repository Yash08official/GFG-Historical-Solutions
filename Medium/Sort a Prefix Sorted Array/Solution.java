
import java.util.*;

class Solution {
    public void sortLastM(int[] arr, int m) {
        int n = arr.length - m;

        // Step 1: Sort the last m elements
        Arrays.sort(arr, n, arr.length);

        // Step 2: Merge both sorted portions
        int[] temp = new int[arr.length];

        int i = 0;
        int j = n;
        int k = 0;

        while (i < n && j < arr.length) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        // Copy remaining elements from first portion
        while (i < n) {
            temp[k++] = arr[i++];
        }

        // Copy remaining elements from second portion
        while (j < arr.length) {
            temp[k++] = arr[j++];
        }

        // Copy sorted result back into original array
        for (int p = 0; p < arr.length; p++) {
            arr[p] = temp[p];
        }
    }
}
