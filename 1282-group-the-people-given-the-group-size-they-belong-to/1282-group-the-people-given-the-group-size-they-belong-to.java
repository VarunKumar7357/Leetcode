class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        List<List<Integer>> res= new ArrayList<>();
        HashMap<Integer, ArrayList<Integer>> map= new HashMap<>();

        for(int i=0;i<groupSizes.length;i++){
            int size=groupSizes[i];
            List<Integer> group= map.computeIfAbsent(size, k -> new ArrayList<>());
            group.add(i);

             if(group.size()==size){
                  res.add(new ArrayList<>(group));
                  group.clear();
             }
        }
       return res;
    }
}