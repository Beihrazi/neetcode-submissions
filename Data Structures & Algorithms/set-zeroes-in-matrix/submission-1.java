class Solution {
    public void setZeroes(int[][] matrix) {
        int row = matrix.length, col = matrix[0].length;
        boolean firstRow = false, firstColumn = false;

        for(int i=0;i<row;i++){
            if(matrix[i][0] == 0) firstColumn = true;
        }
        for(int j=0;j<col;j++){
            if(matrix[0][j] == 0) firstRow = true;
        }

        //scan the whole matrix
        for(int i=1;i<row;i++){
            for(int j=1;j<col;j++){
                if(matrix[i][j] == 0){
                    matrix[0][j] = 0;
                    matrix[i][0] = 0;
                }
            }
        }
        //setting matrix to 0
        for(int i=1;i<row;i++){
            for(int j=1;j<col;j++){
                if(matrix[0][j] == 0 || matrix[i][0] == 0){
                    matrix[i][j] = 0;
                }
            }
        }

        //checking the first row and col
        if(firstRow){
            Arrays.fill(matrix[0], 0);
        }
        if(firstColumn){
            for(int i=0;i<row;i++){
                matrix[i][0] = 0;
            }
        }
    }
}
