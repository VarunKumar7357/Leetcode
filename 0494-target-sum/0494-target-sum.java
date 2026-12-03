class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        HashMap<Integer, Integer> dp= new HashMap<>();
        dp.put(0,1);
        for(int i: nums){
            HashMap<Integer,Integer> nextdp= new HashMap<>();
            for(int j: dp.keySet()){
                int count=dp.get(j);
                nextdp.put(i+j, nextdp.getOrDefault(i+j,0)+count);
                nextdp.put(j-i, nextdp.getOrDefault(j-i,0)+count);
            }
            dp=nextdp;
        }

        return dp.getOrDefault(target,0);
    }
}