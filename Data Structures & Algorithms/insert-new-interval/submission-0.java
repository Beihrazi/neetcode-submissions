class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> ls = new ArrayList<>();
        boolean inserted = false;

        for(int[] num : intervals){
            int start = num[0], end = num[1];

            if(end >= newInterval[0] && start <= newInterval[1]){
                newInterval[0] = Math.min(start, newInterval[0]);
                newInterval[1] = Math.max(end, newInterval[1]);
            }
            else if(newInterval[1] < start){
                if(!inserted){
                    ls.add(newInterval);
                    inserted = true;
                }
                ls.add(num);
            }
            else{
                ls.add(num);
            } 
        }
        if(!inserted){
            ls.add(newInterval);
        }

        return ls.toArray(new int[ls.size()][]);
    }
}
