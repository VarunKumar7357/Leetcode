class Solution {
    public int sumOfUnique(int[] nums) {
        int[] ar= new int[101];
        int sum=0;
        for(int i=0;i<nums.length;i++){

            if(ar[nums[i]]==0){
                sum+=nums[i];
                ar[nums[i]]++;
            }
            else if(ar[nums[i]]==1){
                sum-=nums[i];
                ar[nums[i]]=Integer.MAX_VALUE;
            }
        }

        return sum;
    }
}