class Solution {
    public int minDistance(String word1, String word2) {
        int[][] dp = new int[word1.length()][word2.length()];
        for(int[] r : dp){
            Arrays.fill(r,-1);
        }
        return fn(0,0,word1,word2,dp);
    }
    public int fn(int i, int j, String word1, String word2, int[][] dp){
        int m=word1.length(), n=word2.length();

        if(i == m) return n-j;
        if(j == n) return m-i;

        if(dp[i][j] != -1) return dp[i][j];

        if(word1.charAt(i) == word2.charAt(j)){
            return dp[i][j] = fn(i+1, j+1, word1, word2,dp);
        }
        else{
            int replace = 1 + fn(i+1,j+1,word1,word2, dp);
            int delete = 1 + fn(i+1,j,word1,word2, dp);
            int insert = 1 + fn(i, j+1, word1,word2, dp);

            return dp[i][j] =  Math.min(replace, Math.min(delete, insert));
        }
    }
}
