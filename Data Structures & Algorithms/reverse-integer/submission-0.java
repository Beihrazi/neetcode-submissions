class Solution {
    public int reverse(int x) {

        int res = 0;
        while(x != 0){
            int rem = x % 10;
            x = x / 10;

            //positive
            if(res > Integer.MAX_VALUE / 10 || (res == Integer.MAX_VALUE && rem > 7)) return 0;
            //negative
            if(res < Integer.MIN_VALUE / 10 || (res == Integer.MIN_VALUE && rem < -8)) return 0;

            res = res * 10 + rem;
        }
        return res;
    }
}
