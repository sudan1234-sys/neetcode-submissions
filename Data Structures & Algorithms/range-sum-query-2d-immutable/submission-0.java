class NumMatrix {
    int [][] matrix;

    public NumMatrix(int[][] matrix) {
        this.matrix=new int [matrix.length][matrix[0].length];
        int sum = 0;
        for(int i=0;i<matrix[0].length;i++){
            sum=sum+matrix[0][i];
            this.matrix[0][i]=sum;
        }
       
        for(int i = 1; i<matrix.length; i++){
            int rowSum = 0;
            for(int j = 0; j<matrix[i].length; j++){
                rowSum+=matrix[i][j];
                this.matrix[i][j]=rowSum+this.matrix[i-1][j]; 
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        if(row1==0 && col1==0){
            return matrix[row2][col2];
        }
        if(row1>0  && col1>0){
        return matrix[row2][col2]-matrix[row1-1][col2]-matrix[row2][col1-1]+matrix[row1-1][col1-1];
        }
        if(col1==0){
            return matrix[row2][col2]-matrix[row1-1][col2];
        }
        if(row1==0){
            return matrix[row2][col2]-matrix[row2][col1-1];
        }
        return -1;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */