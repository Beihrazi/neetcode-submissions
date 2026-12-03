class Solution {
    public int numDistinct(String s, String t) {
        int[][] dp = new int[s.length() + 1][t.length() + 1];
        for(int[] r : dp){
            Arrays.fill(r,-1);
        }
        return fn(0,0,s,t,dp);
    }
    public int fn(int i, int j, String s, String t, int[][] dp){
        int m = s.length(), n = t.length();

        if(j == n) return 1;
        if(i == m) return 0;

        if(dp[i][j] != -1) return dp[i][j];
        int take = 0, skip = 0;
        if(s.charAt(i) == t.charAt(j)){
            take = fn(i+1, j+1, s, t,dp);
            skip = fn(i+1,j,s,t,dp);
        }else{
            skip = fn(i+1,j,s,t,dp);
        }

        return dp[i][j] = take + skip;
    }
}
