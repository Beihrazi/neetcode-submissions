class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        int[] dp = new int[n+2];
        int[] dp2 = new int[n+2];
      
        return Math.max(fn(0, n-1, nums, dp), fn(1,n, nums, dp2));
    }
    public int fn(int j, int n, int[] nums, int[] dp){

        for(int i=n-1;i>=j;i--){
            int skip = dp[i+1];
            int take = nums[i] + dp[i+2];
            dp[i] = Math.max(skip, take);
        }
        return dp[j];

    }
}
