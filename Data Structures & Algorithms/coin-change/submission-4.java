class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n+1][amount+1];
        for(int[] r : dp){
            Arrays.fill(r, -1);
        }
        int res = fn(0,coins,amount,dp);
        return res == Integer.MAX_VALUE ? -1 : res;
    }
    public int fn(int i, int[] coins, int amount, int[][] dp){
        if(amount == 0) return 0;
        if(i == coins.length) return Integer.MAX_VALUE;

        if(dp[i][amount] != -1) return dp[i][amount];

        int skip = fn(i+1, coins, amount,dp);
        int take = Integer.MAX_VALUE;
        if(coins[i] <= amount){
            int res = fn(i, coins, amount - coins[i], dp);
            if(res != Integer.MAX_VALUE){
                take = 1 + res;
            }
        }
        return dp[i][amount] = Math.min(skip, take);
    }
}
