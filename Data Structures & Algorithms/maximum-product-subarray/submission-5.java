class Solution {
    public int maxProduct(int[] nums) {
        //2,-3,-4,5;
        int max = nums[0], min = nums[0], res = nums[0];
        for(int i=1;i<nums.length;i++){
            int curmax = Math.max(nums[i], Math.max(max * nums[i], min * nums[i]));
            int curmin = Math.min(nums[i], Math.min(max * nums[i], min * nums[i]));
            max = curmax;
            min = curmin;
            res = Math.max(res, max);
        }
        return res;
    }
}
