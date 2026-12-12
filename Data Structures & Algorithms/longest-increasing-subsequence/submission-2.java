class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n+1][n+1];
        for(int[] r : dp){
            Arrays.fill(r,-1);
        }
        return fn(0, -1, nums, dp);
    }
    public int fn(int i, int prevIndex, int[] nums, int[][] dp){
        if(i == nums.length) return 0;

        if(dp[i][prevIndex +1] != -1) return dp[i][prevIndex+1];
        int skip = fn(i+1, prevIndex, nums,dp);
        int take = 0;
        if(prevIndex == -1 || nums[prevIndex] < nums[i]){
            take = 1 + fn(i+1, i,nums,dp);
        }

        return dp[i][prevIndex + 1] = Math.max(skip, take);
    }
}
