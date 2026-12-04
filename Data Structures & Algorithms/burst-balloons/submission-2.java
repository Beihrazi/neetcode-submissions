class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] nnum = new int[n + 2];
        nnum[0] = 1;
        nnum[n+1] = 1;
        for(int i=0;i<n;i++){
            nnum[i+1] = nums[i];
        }
        int[][] dp = new int[n+1][n+1];
        for(int[] r : dp){
            Arrays.fill(r, -1);
        }
        return fn(nnum, 1, n, dp);
    }
    public int fn(int[] nnum, int left, int right, int[][] dp){
        if(left > right) return 0;

        if(dp[left][right] != -1) return dp[left][right];

        int max = 0;
        for(int i=left;i<=right;i++){
            int coin = nnum[left-1] * nnum[i] * nnum[right+1];
            int leftcoin = fn(nnum, left, i-1, dp);
            int rightcoin = fn(nnum, i+1, right, dp);

            int sum = leftcoin + rightcoin + coin;

            max = Math.max(max, sum);
        }
        return dp[left][right] = max;
    }
}
