class Solution {
    int shortestPath(int x, int y) {
        int distance = 0;

        while (x != y) {

            if (x > y) {
                x = x / 2;
            } else {
                y = y / 2;
            }

            distance++;
        }

        return distance;
    }
}
