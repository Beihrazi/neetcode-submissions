class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        Map<String, Integer> map = new HashMap<>();
        return fn(0,0,target,nums, map);
    }
    public int fn(int i, int sum, int target, int[] nums, Map<String, Integer> map){
        if(i==nums.length){
            if(sum == target) return 1;
            else return 0;
        }
        String key = i+","+sum;

        if(map.containsKey(key)) return map.get(key);
        int left = fn(i+1, sum + nums[i], target, nums, map);
        int right = fn(i+1, sum - nums[i], target, nums, map);
        
        map.put(key, left + right);
        return map.get(key);
    }
}
