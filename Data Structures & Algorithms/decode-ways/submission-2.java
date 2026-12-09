class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        return fn(0, s,dp);
    }
    public int fn(int i, String s, int[] dp){
        if(i == s.length()) return 1;
        if(s.charAt(i) == '0') return 0;

        if(dp[i] != -1) return dp[i];

        int single = fn(i+1,s,dp);
        int doubleD = 0;
        if(i+1 < s.length() && Integer.parseInt(s.substring(i,i+2)) <= 26){
            doubleD = fn(i+2,s,dp);
        }
        return dp[i] = single + doubleD;
    }
    
}
