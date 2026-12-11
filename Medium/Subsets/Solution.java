
class Solution {

    public ArrayList<ArrayList<Integer>> subsets(int arr[]) {

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        ArrayList<Integer> current = new ArrayList<>();

        generate(arr, 0, current, ans);

        return ans;
    }

    private void generate(int arr[],
                          int index,
                          ArrayList<Integer> current,
                          ArrayList<ArrayList<Integer>> ans) {

        // Base case: all elements have been considered
        if (index == arr.length) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // Choice 1: Include the current element
        current.add(arr[index]);

        generate(arr, index + 1, current, ans);

        // Backtracking: remove the current element
        current.remove(current.size() - 1);

        // Choice 2: Exclude the current element
        generate(arr, index + 1, current, ans);
    }
}
