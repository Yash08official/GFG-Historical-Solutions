
class Solution {
    public int[] findLeastGreater(int[] arr) {

        int n = arr.length;
        int[] ans = new int[n];

        TreeSet<Integer> set = new TreeSet<>();

        for (int i = n - 1; i >= 0; i--) {

            Integer greater = set.higher(arr[i]);

            if (greater == null) {
                ans[i] = -1;
            } else {
                ans[i] = greater;
            }

            set.add(arr[i]);
        }

        return ans;
    }
}
