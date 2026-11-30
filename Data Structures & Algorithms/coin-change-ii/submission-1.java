class Solution {
    public int change(int amount, int[] coins) {
        int[][] dp = new int[coins.length][amount + 1];
        for(int[] r : dp){
            Arrays.fill(r, -1);
        }
        return fn(0,amount,coins, dp);
    }
    public int fn(int i, int amount, int[] coins,int[][] dp){
        
        if(amount == 0) return 1;
        if(i == coins.length || amount < 0) return 0;

        if(dp[i][amount] != -1) return dp[i][amount];
       int take = fn(i,amount - coins[i],coins, dp);
       int skip = fn(i + 1, amount, coins, dp);

       return dp[i][amount] =  take + skip;
    }
}
