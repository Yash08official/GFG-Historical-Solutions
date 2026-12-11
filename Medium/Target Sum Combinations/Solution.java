
class Solution {

    public ArrayList<ArrayList<Integer>> targetSumComb(int[] arr, int target) {

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        Arrays.sort(arr);

        backtrack(arr, target, 0, new ArrayList<>(), result);

        return result;
    }

    private void backtrack(int[] arr, int remaining, int start,
                           ArrayList<Integer> current,
                           ArrayList<ArrayList<Integer>> result) {

        // Target achieved
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < arr.length; i++) {

            // Since array is sorted, larger elements can be skipped
            if (arr[i] > remaining) {
                break;
            }

            // Choose the current element
            current.add(arr[i]);

            // Use the same index because repetition is allowed
            backtrack(arr, remaining - arr[i], i, current, result);

            // Backtrack
            current.remove(current.size() - 1);
        }
    }
}
