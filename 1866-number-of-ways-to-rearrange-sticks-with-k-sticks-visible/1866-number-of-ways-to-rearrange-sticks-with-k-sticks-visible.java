
class Solution {
    public int rearrangeSticks(int n, int k) {
        int MOD = 1_000_000_007;
        long[] dp = new long[k + 1];
        dp[0] = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = Math.min(i, k); j >= 1; j--) {
                dp[j] = (dp[j - 1] + 
                         (i - 1L) * dp[j]) % MOD;
            }
            dp[0] = 0;
        }
        return (int) dp[k];
    }
}
