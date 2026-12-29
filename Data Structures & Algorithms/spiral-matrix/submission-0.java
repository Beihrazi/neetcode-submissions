class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int left = 0, right = matrix[0].length, top = 0, bottom = matrix.length;

        while(left < right && top < bottom){
            int l = left;
            //l-r
            while(l < right){
                res.add(matrix[top][l++]);
            }
            top++;

            //t - b
            int t = top;
            while(t < bottom){
                res.add(matrix[t++][right - 1]);
            }
            right--;

            //r - l
            int r = right-1;
            while(top < bottom && left <= r){
                res.add(matrix[bottom-1][r--]);
            }
            bottom--;

            //b - t
            int b = bottom-1;
            while(left < right && top <= b){
                res.add(matrix[b--][left]);
            }
            left++;
        }
        return res;
    }
}
