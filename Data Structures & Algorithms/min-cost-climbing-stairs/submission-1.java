class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] dp = new int[cost.length];
        Arrays.fill(dp, -1);
        return Math.min(fn(0,cost,dp), fn(1,cost,dp));
    }
    public int fn(int i, int[] cost, int[] dp){
        if(i >= cost.length) return 0;

        if(dp[i] != -1) return dp[i];
        int oneStep = cost[i] + fn(i+1, cost,dp);
        int twoStep = cost[i] + fn(i+2, cost,dp);

        return dp[i] = Math.min(oneStep, twoStep);

    }
}
