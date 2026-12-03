class Solution {
    int[] dp;

    public int numSquares(int n) {

        dp = new int[n + 1];

        List<Integer> ps = new ArrayList<>();

        // Generate perfect squares in descending order
        for (int i = (int) Math.sqrt(n); i >= 1; i--)
            ps.add(i * i);

        return permutation(ps, n);
    }

    int permutation(List<Integer> ps, int n) {

        if (n == 0)
            return 0;

        if (dp[n] != 0)
            return dp[n];

        dp[n] = n;

        for (int x : ps) {

            if (x <= n) {
                dp[n] = Math.min(
                    dp[n], 1 + permutation(ps, n - x)
                );
            }

            // Cannot get better than one perfect square
            if (dp[n] == 1)
                return 1;
        }

        return dp[n];
    }
}
