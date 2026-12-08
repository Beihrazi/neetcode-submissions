class Solution {
    int start = 0, len = 0;
    public String longestPalindrome(String s) {
        for(int i=0;i<s.length();i++){
            fn(i,i,s);
            fn(i,i+1,s);
        }
        return s.substring(start, start + len);
    }
    public void fn(int l, int r, String s){
        while(l>=0 && r<s.length() && s.charAt(l) == s.charAt(r)){
            if(r-l+1 > len){
                len = r-l+1;
                start = l;
            }
            l--;
            r++;
        }
    }
}
