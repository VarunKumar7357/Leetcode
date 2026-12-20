class Solution {
    public int maximumSum(int[] nums) {
        int max=Integer.MIN_VALUE;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0;i<nums.length;i++){
             int a = nums[i];
             int digitsum=0;
             while(a>0){
                 digitsum= digitsum+a%10;
                 a=a/10;
             }
             if(map.containsKey(digitsum)){
                int sum= nums[i]+map.get(digitsum);
                max= Math.max(max, sum);
                map.put(digitsum, Math.max(map.get(digitsum), nums[i]));
             }else{
             map.put(digitsum, nums[i]);
             }
        }

        return max==Integer.MIN_VALUE? -1: max;
    }
}