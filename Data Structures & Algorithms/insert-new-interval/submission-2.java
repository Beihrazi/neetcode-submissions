class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> ls = new ArrayList<>();
        
        for(int[] num : intervals){
            if(num[1] < newInterval[0]){
                ls.add(num);

            }
            //current interval after new interval
            else if(num[0] > newInterval[1]){
                ls.add(newInterval);
                newInterval = num;

            }
            //overlapping
            else{
                newInterval[0] = Math.min(newInterval[0], num[0]);
                newInterval[1] = Math.max(newInterval[1], num[1]);
            }
        }
        ls.add(newInterval);
        return ls.toArray(new int[ls.size()][]);
    }
}
