class Solution {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        Deque<int[]> q = new ArrayDeque<>();
        int fresh = 0;

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==2){
                    q.offer(new int[]{i,j});
                }
                else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }

        if(fresh == 0) return 0;

        int minutes=0;
         int[][] dirs = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

         while(!q.isEmpty() && fresh>0){
            int size= q.size();
            minutes++;

            for(int k=0;k<size;k++){
                int[] cur= q.poll();

                 for (int[] d : dirs) {
                    int nr = cur[0] + d[0];
                    int nc = cur[1] + d[1];

                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2; 
                        fresh--;
                        q.offer(new int[]{nr, nc});
                    }
            }
            }
         }
          return fresh == 0 ? minutes : -1;
    }
    }