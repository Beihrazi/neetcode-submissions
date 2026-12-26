class Solution {
    public int reverseBits(int n) {
        int res = 0;
        for(int i=0;i<=31;i++){
            //1100
            int bit = n & 1;
            res = res << 1;
            if(bit == 1){
                res = res + 1;
            }
            n = n>>1;

        }
        return res;
    }
}
