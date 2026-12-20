class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> res = new ArrayList<>();

        Map<Character, Integer> hm = new HashMap<>();
        for(int i = s.length()-1;i>=0;i--){
            hm.putIfAbsent(s.charAt(i), i);
        }
        int end = 0, size = 0;
        for(int i=0;i<s.length();i++){
            size++;

            if(hm.get(s.charAt(i)) > end){
                end = hm.get(s.charAt(i));
            }

            if(i == end){
                res.add(size);
                size = 0;
            }
        }

        return res;
    }
}
