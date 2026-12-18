class Solution {
    public int maxSubArray(int[] nums) {
        int sum  =0, n = nums.length, max = Integer.MIN_VALUE;
        for(int i : nums){
            sum = Math.max(i, sum + i);
            max = Math.max(max, sum);
        }
        return max;
    }
}
