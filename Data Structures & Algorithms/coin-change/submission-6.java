class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, -1);

        int res = fn(coins, amount,dp);
        return res == Integer.MAX_VALUE ? -1 : res;
    }
    public int fn(int[] coins, int amount, int[] dp){
        if(amount == 0) return 0;

        if(dp[amount] != -1) return dp[amount];

        int ans = Integer.MAX_VALUE;
        for(int c : coins){
            if(c <= amount){
                int temp = fn(coins, amount - c, dp);
                if(temp != Integer.MAX_VALUE){
                    ans = Math.min(ans, 1 + temp);
                }
            }
        }
        return dp[amount] = ans;

    }
    
}
