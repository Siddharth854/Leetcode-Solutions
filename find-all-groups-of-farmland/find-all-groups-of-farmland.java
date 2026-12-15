import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    int r = i;
                    int c = j;

                    // Find the bottom boundary of this rectangle
                    while (r < m && land[r][j] == 1) {
                        r++;
                    }

                    // Find the right boundary of this rectangle
                    while (c < n && land[i][c] == 1) {
                        c++;
                    }

                    int bottomRow = r - 1;
                    int rightCol = c - 1;

                    // Mark all cells in the rectangle as visited
                    for (int row = i; row <= bottomRow; row++) {
                        for (int col = j; col <= rightCol; col++) {
                            land[row][col] = 0;
                        }
                    }

                    result.add(new int[]{i, j, bottomRow, rightCol});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
