class Solution {

    public int combinationSum4(int[] nums, int target) {
        int[] memo = new int[target + 1];

        Arrays.fill(memo, -1);

        return dfs(nums, target, memo);
    }

    private int dfs(int[] nums, int remaining, int[] memo) {

        if (remaining == 0)
            return 1;

        if (memo[remaining] != -1)
            return memo[remaining];

        int count = 0;

        for (int num : nums) {
            if (num <= remaining) {
                count += dfs(nums, remaining - num, memo);
            }
        }

        return memo[remaining] = count;
    }
}