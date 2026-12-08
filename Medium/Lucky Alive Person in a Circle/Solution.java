
class Solution {
    static int find(int n) {

        int power = 1;

        while (power * 2 <= n) {
            power *= 2;
        }

        return 2 * (n - power) + 1;
    }
}
