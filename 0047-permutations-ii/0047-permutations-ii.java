class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> permuteUnique(int[] nums) {
        res= new ArrayList<>();
        boolean[] visited= new boolean[nums.length];
        helper(visited, nums, new ArrayList<>());

        return res;
    }

    public void helper(boolean[] visited, int[] nums, List<Integer> list){
        if(list.size()==nums.length && !res.contains(list)){
            res.add(new ArrayList<>(list));
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(!visited[i]){
                list.add(nums[i]);
                visited[i]=true;
                helper(visited, nums, list);
                visited[i]=false;
                list.remove(list.size()-1);
            }
        }
    }
}