class Solution {
    public int pivotIndex(int[] nums) {
        int n= nums.length;
        int[] leftsum = new int[n];
        int[] rightsum = new int[n];
        int run=0;

        for(int i=0;i<n;i++){
            run+=nums[i];
            leftsum[i]=run;
        }
        int total=leftsum[n-1];
        for(int i=0;i<n;i++){
            int sum= total- leftsum[i]+nums[i];

            if(sum== leftsum[i]){
                return i;
            }
        }
        return -1;
    }
}