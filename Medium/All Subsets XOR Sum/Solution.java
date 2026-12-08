
class Solution {
    int subsetXORSum(int arr[]) {

        int xor = 0;

        // XOR all array elements
        for (int num : arr) {
            xor |= num;
        }

        // Every set bit appears in half of all subsets
        return xor << (arr.length - 1);
    }
}
