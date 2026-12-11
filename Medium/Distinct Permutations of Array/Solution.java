
class Solution {

    public static ArrayList<ArrayList<Integer>> uniquePerms(int[] arr) {

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        // Sort to bring duplicate elements together
        Arrays.sort(arr);

        boolean[] visited = new boolean[arr.length];

        ArrayList<Integer> current = new ArrayList<>();

        generate(arr, visited, current, ans);

        return ans;
    }

    private static void generate(int[] arr,
                                 boolean[] visited,
                                 ArrayList<Integer> current,
                                 ArrayList<ArrayList<Integer>> ans) {

        // Base case: permutation is complete
        if (current.size() == arr.length) {
            ans.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < arr.length; i++) {

            // Skip already used elements
            if (visited[i]) {
                continue;
            }

            // Skip duplicates at the same recursion level
            if (i > 0 && arr[i] == arr[i - 1] && !visited[i - 1]) {
                continue;
            }

            // Choose current element
            visited[i] = true;
            current.add(arr[i]);

            generate(arr, visited, current, ans);

            // Backtracking
            current.remove(current.size() - 1);
            visited[i] = false;
        }
    }
}
