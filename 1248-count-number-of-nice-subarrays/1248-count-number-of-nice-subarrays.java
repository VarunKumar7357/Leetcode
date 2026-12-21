class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int[] freq= new int[nums.length+1];

        freq[0]=1;

        int oddcount=0;
        int res=0;
        
        for(int num: nums){
            oddcount+=(num & 1);

            if(oddcount>=k){
                res+=freq[oddcount-k];
            }

            freq[oddcount]++;
        }
        return res;
    }
}