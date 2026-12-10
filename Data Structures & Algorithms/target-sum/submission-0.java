
class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int total = 0;

        for (int num : nums) {
            total += num;
        }

        // Target is not possible
        if (Math.abs(target) > total) {
            return 0;
        }

        // Convert Target Sum into Subset Sum
        int sum = total + target;

        if (sum % 2 != 0) {
            return 0;
        }

        int required = sum / 2;

        int n = nums.length;
        int[][] dp = new int[n + 1][required + 1];

        // Base case
        dp[0][0] = 1;

        // Tabulation
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= required; j++) {

                // Don't take current element
                dp[i][j] = dp[i - 1][j];

                // Take current element
                if (j >= nums[i - 1]) {
                    dp[i][j] += dp[i - 1][j - nums[i - 1]];
                }
            }
        }

        return dp[n][required];
    }
}
