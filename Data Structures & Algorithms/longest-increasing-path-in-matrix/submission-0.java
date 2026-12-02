class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length, ans = 0;
        int[][] directions = {
            {-1,0}, {1,0}, {0,-1}, {0,1}
        };
        int[][] dp = new int[m + 1][n + 1];
        for(int[] r : dp){
            Arrays.fill(r,-1);
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                ans = Math.max(ans, fn(i,j,-1, matrix, directions, dp));
            }
        }
        return ans;
    }
    public int fn(int i, int j, int prev, int[][] matrix, int[][] directions, int[][] dp){
        if(i<0 || i>=matrix.length || j<0 || j>= matrix[0].length) return 0;

        int cur = matrix[i][j];
        if(cur <= prev){
            return 0;
        }
        
        if(dp[i][j] != -1) return dp[i][j];
        int max = 0;

        for(int[] dir : directions){
            int nr = i + dir[0];
            int nc = j + dir[1];

            max = Math.max(max, fn(nr,nc,cur,matrix, directions, dp));
        }
        
        return dp[i][j] = max + 1;
    }
}
