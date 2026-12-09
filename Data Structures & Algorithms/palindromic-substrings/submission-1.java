class Solution {
    public int countSubstrings(String s) {
        int sum = 0;
        for(int i=0;i<s.length();i++){
            int odd = fn(i,i,s);
            int even = fn(i,i+1,s);
            sum += odd + even;
        }
        return sum;
    }
    public int fn(int l, int r, String s){
        int count = 0;
        while(l>=0 && r<s.length() && s.charAt(l) == s.charAt(r)){
            count++;
            l--;
            r++;
        }
        return count;
    }
}
