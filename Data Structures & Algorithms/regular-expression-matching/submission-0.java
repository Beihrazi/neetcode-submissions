class Solution {
    public boolean isMatch(String s, String p) {
        Boolean[][] dp = new Boolean[s.length() +1][p.length()+1];

        return fn(0,0,s,p, dp);
    }
    public boolean fn(int i, int j, String s, String p, Boolean[][] dp){
        if(j == p.length()){
            return i == s.length();
        }
        if(dp[i][j] != null) return dp[i][j];

        //special case
        if(j+1 < p.length() && p.charAt(j+1) == '*'){
            boolean skip = fn(i,j+2,s,p,dp);
            boolean take = match(i,j,s,p) && fn(i+1,j,s,p,dp);

            return dp[i][j] = skip || take;
        }
        //normal case
        if(match(i,j,s,p)){
            return dp[i][j] = fn(i+1,j+1,s,p,dp);
        }
        return dp[i][j] = false;
    }
    public boolean match(int i, int j, String s, String p){
        boolean match = false;
        if(i<s.length() && (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.')){
                match = true;
        }
        return match;
    }
    
}
