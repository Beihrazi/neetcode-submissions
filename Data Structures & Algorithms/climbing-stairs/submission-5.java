class Solution {
    public int climbStairs(int n) {
        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        return fn(0,n, dp);
    }
    public int fn(int i, int n, int[] dp){
        if(i == n) return 1; // reach the destination
        if(i > n) return 0; //cross the destination

        if(dp[i] != -1) return dp[i];
        int oneStep = fn(i+1, n, dp);
        int twoStep = fn(i+2, n, dp);

        return dp[i] = oneStep + twoStep;

    }
}
