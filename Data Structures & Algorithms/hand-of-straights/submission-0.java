class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length;
        if(n % groupSize != 0) return false;

        HashMap<Integer, Integer> hm = new HashMap<>();
        Arrays.sort(hand);

        for(int i : hand){
            hm.put(i, hm.getOrDefault(i,0) + 1);
        }

        for(int i : hand){

            if(hm.get(i) == 0) continue;
            int start = i;

            for(int j =0;j<groupSize;j++){
                int expected= start + j;
                int freq = hm.getOrDefault(expected,0);
                if(freq == 0) return false;

                hm.put(expected, freq - 1);
            }
        }
        return true;
    }
}
