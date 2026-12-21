class Solution {
    public int[] runningSum(int[] nums) {
        int[] ar= new int[nums.length];
        int running=0;

        for(int i=0;i<nums.length;i++){
             running+=nums[i];
             ar[i]=running;
        }
        return ar;
    }
}