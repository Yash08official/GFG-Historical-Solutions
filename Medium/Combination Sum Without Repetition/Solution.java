
class Solution {
    public ArrayList<ArrayList<Integer>> uniqueCombinations(int[] arr, int target) {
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

            // Skip duplicate elements at the same recursion level
            if (i > start && arr[i] == arr[i - 1]) {
                continue;
            }

            // No need to explore larger elements
            if (arr[i] > remaining) {
                break;
            }

            // Choose current element
            current.add(arr[i]);

            // Move to i + 1 because each element can be used only once
            backtrack(arr, remaining - arr[i], i + 1,
                      current, result);

            // Backtrack
            current.remove(current.size() - 1);
        }
    }
}
