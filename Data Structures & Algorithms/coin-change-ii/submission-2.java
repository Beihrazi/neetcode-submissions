class Solution {
    public int change(int amount, int[] coins) {
        int[][] dp = new int[coins.length + 1][amount + 1];
        int n = coins.length;

        for(int i=0;i<=n;i++){
            dp[i][0] = 1;
        }

        for(int i=n-1;i>=0;i--){
            for(int a=1;a<=amount;a++){
                int skip = dp[i + 1][a];

                int take = 0;
                if(a >= coins[i]){
                    take = dp[i][a-coins[i]];
                }

                dp[i][a] = skip + take;
            }
        }
        return dp[0][amount];
    }
   
}
