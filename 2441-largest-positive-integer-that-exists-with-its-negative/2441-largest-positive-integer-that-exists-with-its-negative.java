class Solution {
    public int findMaxK(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int a=-1;
        for(int i=0; i<nums.length;i++){

            if(set.contains(-nums[i])){
                  a= Math.max(a, Math.abs(nums[i]));
            }
            else{
                set.add(nums[i]);
            }
        }
        return a;
    }
}