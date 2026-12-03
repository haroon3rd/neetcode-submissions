class Solution {
    public int maxEnvelopes(int[][] envelopes) {

        int n = envelopes.length;

        // Sort by width
        Arrays.sort(envelopes, (a, b) ->
            Integer.compare(a[0], b[0]));

        int[] dp = new int[n];
        Arrays.fill(dp, 1);

        int max = 0;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < i; j++) {

                // Check both width and height
                if (envelopes[j][0] < envelopes[i][0] &&
                    envelopes[j][1] < envelopes[i][1]) {

                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }

            max = Math.max(max, dp[i]);
        }

        return max;
    }
}