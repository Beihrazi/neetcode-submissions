class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
      //for every query need to find the length of shortest interval

      //[2,0],[3,1],[1,2] after sorting [1,2],[2,0],[3,1]
      //[1,2]: len = 2, res[2] = 2
    
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));
        int[][] sortedQuery = new int[queries.length][2];
        int[] res = new int[queries.length];
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));

        for(int i=0;i<queries.length;i++){
            sortedQuery[i][0] = queries[i];
            sortedQuery[i][1] = i;
        }
        Arrays.sort(sortedQuery, (a,b) -> Integer.compare(a[0], b[0]));

        int i = 0, n = intervals.length;

        for(int[] num : sortedQuery){

            while(i<n && intervals[i][0] <= num[0]){
                int len = intervals[i][1] - intervals[i][0] + 1;
                
                pq.add(new int[]{len, intervals[i][1]});
                i++;
            }

            while(!pq.isEmpty() && pq.peek()[1] < num[0]){
                pq.poll();
            }

            res[num[1]] = pq.isEmpty() ? -1 : pq.peek()[0];
        }
        return res;
    }
}
