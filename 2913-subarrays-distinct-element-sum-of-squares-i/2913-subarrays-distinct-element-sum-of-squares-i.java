
import java.util.*;

class Solution {
    static final long MOD = 1_000_000_007L;

    long[] sum, sq, lazy;
    int n;

    public int sumCounts(List<Integer> nums) {
        n = nums.size();

        sum = new long[4 * n];
        sq = new long[4 * n];
        lazy = new long[4 * n];

        Map<Integer, Integer> last = new HashMap<>();
        long ans = 0;

        for (int i = 0; i < n; i++) {
            int x = nums.get(i);
            int prev = last.getOrDefault(x, -1);

            update(1, 0, n - 1, prev + 1, i);

            ans = (ans + sq[1]) % MOD;
            last.put(x, i);
        }

        return (int) ans;
    }

    void apply(int node, int left, int right, long delta) {
        long len = right - left + 1L;

        sq[node] = (
            sq[node]
            + 2 * delta * sum[node] % MOD
            + delta * delta % MOD * len % MOD
        ) % MOD;

        sum[node] = (
            sum[node] + delta * len
        ) % MOD;

        lazy[node] = (lazy[node] + delta) % MOD;
    }

    void push(int node, int left, int right) {
        if (lazy[node] == 0 || left == right) {
            return;
        }

        int mid = left + (right - left) / 2;

        apply(node * 2, left, mid, lazy[node]);
        apply(node * 2 + 1, mid + 1, right, lazy[node]);

        lazy[node] = 0;
    }

    void pull(int node) {
        sum[node] = (sum[node * 2] + sum[node * 2 + 1]) % MOD;
        sq[node] = (sq[node * 2] + sq[node * 2 + 1]) % MOD;
    }

    void update(int node, int left, int right,
                int ql, int qr) {

        if (ql > right || qr < left) {
            return;
        }

        if (ql <= left && right <= qr) {
            apply(node, left, right, 1);
            return;
        }

        push(node, left, right);

        int mid = left + (right - left) / 2;

        update(node * 2, left, mid, ql, qr);
        update(node * 2 + 1, mid + 1, right, ql, qr);

        pull(node);
    }
}
