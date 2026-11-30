class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> findSubsequences(int[] nums) {
        res= new ArrayList<>();

        helper(0, nums, new ArrayList<>());

        return res;
    }

    public void helper(int length, int[] nums, List<Integer> list){
        if(list.size()>=2 ){
            res.add(new ArrayList<>(list));
        }

        HashSet<Integer> set= new HashSet<>();

        for(int i=length;i<nums.length;i++){

            if(set.contains(nums[i])){
                continue;
            }

            if(list.isEmpty() || list.get(list.size()-1)<=nums[i]){
                set.add(nums[i]);
                list.add(nums[i]);
                helper(i+1, nums, list);
                list.remove(list.size()-1);
            }
        }
    }
}