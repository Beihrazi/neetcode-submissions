class Solution {
    public boolean canPartition(int[] nums) {
        int n = nums.length, sum = 0;
        for(int i: nums){
            sum += i;
        }
        int target = sum/2;
        Boolean[][] dp = new Boolean[n + 1][target + 1];
        if(sum %2 != 0) return false;
        return fn(0, target, nums, dp);
    }
    public boolean fn(int i, int target, int[] nums, Boolean[][] dp){
        if(target == 0) return true;
        if(i == nums.length || target < 0) return false;

        if(dp[i][target] != null) return dp[i][target];
        boolean skip = fn(i+1, target, nums,dp);
        boolean take = false;

        if(nums[i] <= target){
            take = fn(i+1, target - nums[i], nums,dp);
        }

        return dp[i][target] = skip || take;
    }
}
