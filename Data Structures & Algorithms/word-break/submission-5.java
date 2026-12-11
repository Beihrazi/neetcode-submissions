class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Boolean[] dp = new Boolean[s.length() + 1];
        return fn(0, s, wordDict,dp);
    }
    public boolean fn(int i, String s, List<String> wordDict, Boolean[] dp){
        if(i == s.length()) return true;

        if(dp[i] != null) return dp[i];
        for(String st : wordDict){
            int len = st.length();
            if(i+len <= s.length() && s.substring(i,i + len).equals(st)){
                if(fn(i+len,s,wordDict,dp)){
                    return dp[i] = true;
                }
            }
        }
        return dp[i] = false;
    }
}
