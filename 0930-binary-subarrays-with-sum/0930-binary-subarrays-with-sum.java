class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        HashMap<Integer, Integer> map= new HashMap<>();
        int run=0;
        int count=0;
        map.put(0,1);

        for(int i=0;i<nums.length;i++){
            run+=nums[i];
           count=count+map.getOrDefault(run-goal,0);
           map.put(run, map.getOrDefault(run, 0)+1);
           
        }
        return count;
    }
}