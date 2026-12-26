class Solution {
    public int[] countBits(int n) {
        // 0100
        // 0011
        // 0010
        // 0001
        int[] res = new int[n+1];
        for(int j=0;j<=n;j++){
            int count = 0, i = j;

            while(i!=0){
                if((i & 1) == 1) count++;
                i = i>>1;
            }
            res[j] = count;
        }
        return res;
    }
}
