
class Solution {
    int countPairs(int[][] mat1, int[][] mat2, int x) {
        int n = mat1.length;

        int i = 0;
        int j = n * n - 1;

        int count = 0;

        while (i < n * n && j >= 0) {
            int a = mat1[i / n][i % n];
            int b = mat2[j / n][j % n];

            int sum = a + b;

            if (sum == x) {
                count++;
                i++;
                j--;
            } else if (sum < x) {
                i++;
            } else {
                j--;
            }
        }

        return count;
    }
}
