
import java.util.*;

class Solution {

    public ArrayList<ArrayList<Integer>> searchWord(char[][] mat, String word) {

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        int n = mat.length;
        int m = mat[0].length;
        int len = word.length();

        // All 8 directions
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        // Check every cell as a possible starting position
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                // First character must match
                if (mat[i][j] != word.charAt(0)) {
                    continue;
                }

                // Check all 8 directions
                for (int d = 0; d < 8; d++) {

                    int x = i;
                    int y = j;
                    int index;

                    // Match the complete word in this direction
                    for (index = 0; index < len; index++) {

                        if (x < 0 || x >= n || y < 0 || y >= m ||
                            mat[x][y] != word.charAt(index)) {
                            break;
                        }

                        x += dx[d];
                        y += dy[d];
                    }

                    // Complete word found
                    if (index == len) {
                        ArrayList<Integer> position = new ArrayList<>();
                        position.add(i);
                        position.add(j);

                        result.add(position);
                        break;
                    }
                }
            }
        }

        return result;
    }
}
