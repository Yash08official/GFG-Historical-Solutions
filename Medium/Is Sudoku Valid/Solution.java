
class Solution {
    public boolean isValid(int mat[][]) {

        boolean[][] row = new boolean[9][10];
        boolean[][] col = new boolean[9][10];
        boolean[][] box = new boolean[9][10];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                int num = mat[i][j];

                // Skip empty cells
                if (num == 0) {
                    continue;
                }

                // Find the 3x3 box index
                int boxIndex = (i / 3) * 3 + (j / 3);

                // Check duplicates
                if (row[i][num] ||
                    col[j][num] ||
                    box[boxIndex][num]) {

                    return false;
                }

                // Mark number as visited
                row[i][num] = true;
                col[j][num] = true;
                box[boxIndex][num] = true;
            }
        }

        return true;
    }
}
