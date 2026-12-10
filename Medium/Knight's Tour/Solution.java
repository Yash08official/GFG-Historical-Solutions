
import java.util.*;

class Solution {

    int[] dx = {-2, -2, -1, -1, 1, 1, 2, 2};
    int[] dy = {-1, 1, -2, 2, -2, 2, -1, 1};

    public ArrayList<ArrayList<Integer>> knightTour(int n) {

        int[][] board = new int[n][n];

        for (int[] row : board) {
            Arrays.fill(row, -1);
        }

        board[0][0] = 0;

        if (!solve(0, 0, 1, n, board)) {
            return new ArrayList<>();
        }

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            ArrayList<Integer> row = new ArrayList<>();

            for (int j = 0; j < n; j++) {
                row.add(board[i][j]);
            }

            result.add(row);
        }

        return result;
    }

    private boolean solve(
        int x, int y, int move, int n, int[][] board
    ) {

        if (move == n * n) {
            return true;
        }

        for (int i = 0; i < 8; i++) {

            int nx = x + dx[i];
            int ny = y + dy[i];

            if (nx >= 0 && ny >= 0 &&
                nx < n && ny < n &&
                board[nx][ny] == -1) {

                board[nx][ny] = move;

                if (solve(nx, ny, move + 1, n, board)) {
                    return true;
                }

                // Backtracking
                board[nx][ny] = -1;
            }
        }

        return false;
    }
}
