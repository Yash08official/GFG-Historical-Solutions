
class Solution {
    public ArrayList<Integer> prevSmaller(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();
        TreeSet<Integer> set = new TreeSet<>();

        for (int num : arr) {
            Integer smaller = set.lower(num);

            if (smaller == null) {
                result.add(-1);
            } else {
                result.add(smaller);
            }

            set.add(num);
        }

        return result;
    }
}
