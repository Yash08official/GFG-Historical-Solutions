
class Solution {
    public int maxUniqueSum(int[] a, int[] b) {
        int[] freq = new int[1001];

        int left = 0;
        int sum = 0;
        int maxSum = 0;

        for (int right = 0; right < a.length; right++) {

            // Remove elements until the duplicate is eliminated
            while (freq[a[right]] > 0) {
                freq[a[left]]--;
                sum -= b[left];
                left++;
            }

            // Add the current element
            freq[a[right]]++;
            sum += b[right];

            // Update maximum window sum
            maxSum = Math.max(maxSum, sum);
        }

        return maxSum;
    }
}
