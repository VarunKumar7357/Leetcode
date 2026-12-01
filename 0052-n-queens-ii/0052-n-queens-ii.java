class Solution {
    int count=0;
    public int totalNQueens(int n) {
        char[][] board= new char[n][n];

        helper(board, 0);
        return count;
    }

    public void helper(char[][] board, int row){
          if(row==board.length){
            count++;
            return;
          }
        for(int col= 0; col< board.length;col++){
            if(isValid(board, row, col)){
                board[row][col]='Q';
                helper(board, row+1);
                board[row][col]='.';
            }
        }
    }

    public boolean isValid(char[][] board, int row, int col){
        for(int i=0 ;i< row;i++){
            if(board[i][col]=='Q'){
                 return false;
            }
        }
        for(int i=row-1 , j=col-1; i>=0 && j>=0;i--,j--){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        for(int i=row-1 , j=col+1; i>=0 && j<board.length;i--,j++){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        return true;
    }
}