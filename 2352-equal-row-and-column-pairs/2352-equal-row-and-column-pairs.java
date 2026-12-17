class Solution {
    public int equalPairs(int[][] grid) {
      int n=grid.length;
      int count=0;
      HashMap<List<Integer>, Integer> map = new HashMap<>();

      for(int i=0;i<n;i++){
        List<Integer> list= new ArrayList<>();
        for(int j=0;j<n;j++){
            list.add(grid[i][j]);
        }
        map.put(list, map.getOrDefault(list, 0)+1);
      }

      for(int i=0;i<n;i++){
        List<Integer> list1= new ArrayList<>();
        for(int j=0;j<n;j++){
            list1.add(grid[j][i]);
        }
        count+=map.getOrDefault(list1, 0);
      }
      return count;
    }
}