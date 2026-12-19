class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        if(sum(gas) < sum(cost)) return -1;

        int total = 0, start = 0, n = cost.length;

        for(int i=0;i<n;i++){
            total += gas[i] - cost[i];
            if(total < 0){
                total = 0;
                start = i + 1;
            }
        }

        return start;
    }
    public int sum(int[] gas){
        int total = 0;
        for(int i: gas){
            total += i;
        }
        return total;
    }
}
