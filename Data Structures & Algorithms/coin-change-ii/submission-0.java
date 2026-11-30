class Solution {
    public int change(int amount, int[] coins) {
        int[][] dp = new int[coins.length][amount + 1];
        for(int[] r : dp){
            Arrays.fill(r, -1);
        }
        return fn(0,0,amount,coins, dp);
    }
    public int fn(int start, int sum, int amount, int[] coins, int[][] dp){
       
        if(sum == amount) return 1;
        if(sum > amount) return 0;

        if(dp[start][sum] != -1) return dp[start][sum];
        
        int total = 0;
        for(int i=start;i<coins.length;i++){
            total += fn(i,sum + coins[i], amount, coins, dp);
        }
        return dp[start][sum] = total;
    }
}
