class Solution {
    public boolean isHappy(int n) {
        Set<Integer> hs = new HashSet<>();

        while(!hs.contains(n)){
            hs.add(n);
            int sum = sumOfSquare(n);
            n = sum;
            if(sum == 1) return true;
        }
        return false;
    }
    public int sumOfSquare(int n){
        //121
        int sum = 0;

        while(n!=0){
            int rem = n % 10;
            sum += rem * rem;
            n = n / 10;
        }
        return sum;
    }
    //19 - 82 - 68 - 100 - 1
}
