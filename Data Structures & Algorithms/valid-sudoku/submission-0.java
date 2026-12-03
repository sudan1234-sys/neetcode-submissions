class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Integer>[] colSet = new HashSet[9];
        Set<Integer>[] square = new HashSet[9];
        for(int i = 0; i < 9; i++){
            colSet[i] = new HashSet<>(); 
            square[i] = new HashSet<>();
        }
        for(int i = 0; i < board.length; i++){
            Set<Integer> rowSet = new HashSet<>();
            for(int j = 0; j < board[i].length; j++){
                if(board[i][j]!='.'){
                if(colSet[j].contains(board[i][j] - '0')) return false;
                colSet[j].add(board[i][j] - '0');
                if(rowSet.contains(board[i][j] - '0')) return false;
                rowSet.add(board[i][j] - '0');
                if(square[(i/3)*3 + (j/3)].contains(board[i][j]-'0')) return false;
                square[(i/3)*3 + (j/3)].add(board[i][j]-'0');
                }
            }
        }
        return true;
        
        
    }
}
