class Solution {
    int[][] dp;
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        dp = new int[m][n];

        for (int[] row : dp)
            Arrays.fill(row, -1);

        return dfs(obstacleGrid, 0, 0);
    }

    int dfs(int[][] obstacleGrid, int i, int j) {

        // Out of bounds or obstacle
        if (i >= obstacleGrid.length ||
            j >= obstacleGrid[0].length ||
            obstacleGrid[i][j] == 1)
            return 0;

        // Destination reached
        if (i == obstacleGrid.length - 1 &&
            j == obstacleGrid[0].length - 1)
            return 1;

        // Previously calculated
        if (dp[i][j] != -1)
            return dp[i][j];

        dp[i][j] = dfs(obstacleGrid, i+1, j) +
                   dfs(obstacleGrid, i, j+1);

        return dp[i][j];
    }
}