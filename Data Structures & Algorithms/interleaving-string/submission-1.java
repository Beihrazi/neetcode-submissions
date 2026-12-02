class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        Boolean[][] dp = new Boolean[s1.length() + 1][s2.length() + 1];
        
        return fn(0,0,s1,s2,s3, dp);
    }
    public boolean fn(int i, int j, String s1, String s2, String s3, Boolean[][] dp){
        if(s1.length() + s2.length() != s3.length()) return false;
        if(i == s1.length() && j == s2.length()) return true;

        if(dp[i][j] != null) return dp[i][j];

        boolean takes1 = false, takes2 = false;
        if(i<s1.length() && s1.charAt(i) == s3.charAt(i+j)){
            takes1 = fn(i + 1,j,s1,s2,s3,dp);
        }
        if(j<s2.length() && s2.charAt(j) == s3.charAt(i+j)){
            takes2 = fn(i,j+1,s1,s2,s3,dp);
        }

        return dp[i][j] = takes1 || takes2;
    }
}
