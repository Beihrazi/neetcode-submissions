class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n+2];

        for(int i=n-1;i>=0;i--){
            int skip = dp[i+1];
            int take = nums[i] + dp[i+2];
            dp[i] = Math.max(skip, take);
        }

        return dp[0];
    }
    
}
