class Solution {
    public int minOperations(int[] nums, int x) {
        int totalSum=0;

        for(int i: nums){
            totalSum+=i;
        }

        int target=totalSum-x;
        if(target<0) return -1;
        if(target==0) return nums.length;

        Map<Integer, Integer> map= new HashMap<>();
        map.put(0,-1);

        int prefixSum=0;
        int maxLen=-1;
        
        for(int i=0;i<nums.length;i++){
            prefixSum+=nums[i];

            if(map.containsKey(prefixSum-target)){
                maxLen= Math.max(maxLen,i- map.get(prefixSum-target));
            }

            map.putIfAbsent(prefixSum, i);

        }

        return maxLen==-1? -1: nums.length-maxLen;
    }
}