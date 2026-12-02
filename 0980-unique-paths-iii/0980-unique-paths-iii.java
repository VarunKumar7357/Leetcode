class Solution {
    int count=0;
    public int uniquePathsIII(int[][] grid) {
        

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    dfs(grid,i,j);
                }
            }
        }
        return count;
    }

    public void dfs(int[][] grid, int i, int j){

        if(i<0 || i>= grid.length || j<0 || j>=grid[0].length || grid[i][j]==Integer.MAX_VALUE || grid[i][j]== -1){
            return;
        }

        if (grid[i][j] == 2) {
              if (isValid(grid)) {
                 count++;
                }
            return; 
         }

        grid[i][j]=Integer.MAX_VALUE;

        dfs(grid, i+1, j);
        dfs(grid, i, j+1);
        dfs(grid, i-1, j);
        dfs(grid, i, j-1);

        grid[i][j]=0;

    }

    public boolean isValid(int[][] grid){
        for(int i=0; i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==0){
                     return false;
                }
            }
        }
        return true;
    }
}