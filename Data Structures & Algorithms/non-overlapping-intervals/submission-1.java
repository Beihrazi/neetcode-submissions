class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        int count = 0;
        int[] merged = intervals[0];

        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0] < merged[1]){
                count++;
                if(intervals[i][1] < merged[1]){
                    merged = intervals[i];
                }
            }else{
                merged = intervals[i];
            }
        }
        return count;
    }
}
