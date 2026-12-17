class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();

        int[][] dp = new int[m + 1][n+1];
        for(int[] r : dp){
            Arrays.fill(r, -1);
        }
        return fn(0,0,word1,word2, dp);
    }
    public int fn(int i, int j, String word1, String word2, int[][] dp){
        int m = word1.length(), n = word2.length();
        //both words exhausted
        if(i == m && j == n) return 0;
        //first word exhausted
        if(i == m) return n - j;
        //second word exhausted
        if(j == n) return m - i;

        if(dp[i][j] != -1) return dp[i][j];

        if(i<m && j <n && word1.charAt(i) == word2.charAt(j)){
            return dp[i][j] =  fn(i+1, j+1, word1, word2,dp);
        }
        int min = 0, insert = 0, replace = 0, delete = 0;
        if(i<m){
            insert = 1 + fn(i,j+1,word1,word2, dp);
            replace = 1 + fn(i+1, j+1, word1, word2, dp);
            delete = 1 + fn(i+1,j,word1, word2, dp);
            min = Math.min(insert, Math.min(replace, delete));
        }
        return dp[i][j] =  min;
    }
}
