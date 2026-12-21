class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0],b[0]));
        List<int[]> ls = new ArrayList<>();

        for(int[] num : intervals){
            if(ls.isEmpty() || ls.get(ls.size() - 1)[1] < num[0]){
                ls.add(num);
            }else{
                ls.get(ls.size() -1)[1] = Math.max(ls.get(ls.size() -1)[1], num[1]);
            }
        }
        return ls.toArray(new int[ls.size()][]);
    }
}
