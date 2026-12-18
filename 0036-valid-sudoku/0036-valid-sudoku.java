class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n= board.length;
        boolean[][] row= new boolean[n][n];
        boolean[][] col= new boolean[n][n];
        boolean[][] box= new boolean[n][n];

        for(int r=0; r<n;r++){
            for(int c=0;c<n;c++){
                char ch= board[r][c];

                if(board[r][c]=='.'){
                    continue;
                }

                int num= ch-'1';

                int boxindex= (r/3)*3 + (c/3);

                if(row[r][num] || col[c][num] || box[boxindex][num]){
                       return false;
                }

                row[r][num]=true;
                col[c][num]=true;
                box[boxindex][num]=true;
            }
        }

        return true;
    }
}