
class Solution {
    public int maxLenSub(int[] arr) {
        HashMap<Integer, Integer> dp = new HashMap<>();

        int maxLen = 0;

        for (int x : arr) {
            int prev = Math.max(
                dp.getOrDefault(x, 0),
                Math.max(
                    dp.getOrDefault(x - 1, 0),
                    dp.getOrDefault(x + 1, 0)
                )
            );

            dp.put(x, prev + 1);

            maxLen = Math.max(maxLen, prev + 1);
        }

        return maxLen;
    }
}
