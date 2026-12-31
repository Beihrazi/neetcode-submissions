class Solution {
    public double myPow(double x, int n) {

        int power = n;

        if(power < 0){
            x = 1/x;
            power = -power;
        }

        double res = 1;
        
        while(power != 0){
            if(power%2 != 0){
                res = res * x;
            }
            x = x * x;
            power = power / 2;
        }
        return res;

    }
}
