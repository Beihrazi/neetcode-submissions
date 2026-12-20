class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean[] res = {false, false, false};
        int r = triplets.length;

        for(int[] tri : triplets){
            boolean flag = false;
            for(int j=0;j<3;j++){
                if(tri[j] > target[j]){
                    flag = true;
                    break;
                }
            }
            if(flag) continue;

            //now check for equality sign
            for(int j=0;j<3;j++){
                if(tri[j] == target[j]){
                    res[j] = true;
                }
            }
        }
        return res[0] && res[1] && res[2];
    }
}
