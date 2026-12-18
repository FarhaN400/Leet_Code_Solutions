class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] preNum = new long[n + 1];
        long[] preCost = new long[n + 1];

        // Calculate prefix sums
        for (int i = 0; i < n; i++) {
            preNum[i + 1] = preNum[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;

            for (int j = 0; j < i; j++) {

                long subCost = preCost[i] - preCost[j];

                long remainingCost = preCost[n] - preCost[j];

                long total = dp[j]
                           + preNum[i] * subCost
                           + (long) k * remainingCost;

                dp[i] = Math.min(dp[i], total);
            }
        }

        return dp[n];
    }
}