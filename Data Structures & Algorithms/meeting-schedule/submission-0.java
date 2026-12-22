/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals, (a,b) -> Integer.compare(a.start, b.start));
        
        int n = intervals.size();
        for(int i=0;i<n;i++){
            if(i+1 < n && intervals.get(i).end > intervals.get(i+1).start){
                return false;
            }
        }
        return true;
    }
}
