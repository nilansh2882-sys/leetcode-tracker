
import java.util.*;

class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {

        int n = mat.length;

        int[][] rows = new int[n][2];

        for (int i = 0; i < n; i++) {
            rows[i][0] = weakest(mat[i]);
            rows[i][1] = i;
        }

        Arrays.sort(rows, (a, b) -> {
            if (a[0] == b[0]) {
                return a[1] - b[1];
            }
            return a[0] - b[0];
        });

        int[] ans = new int[k];

        for (int i = 0; i < k; i++) {
            ans[i] = rows[i][1];
        }

        return ans;
    }

    public static int weakest(int[] row) {
        int low = 0;
        int high = row.length - 1;
        int index = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (row[mid] == 1) {
                index = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return index + 1;
    }
}
