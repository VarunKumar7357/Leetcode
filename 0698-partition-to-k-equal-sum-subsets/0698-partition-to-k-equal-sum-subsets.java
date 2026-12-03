class Solution {
    List<List<Integer>> res;
    public boolean canPartitionKSubsets(int[] nums, int k) {
        if(nums == null || nums.length == 0 || k == 0){
            return false;
        }
        res= new ArrayList<>();
        int sum=0;
        for(int i:nums){
            sum+=i;
        }
        if (sum % k != 0) {
            return false;
        }
        Arrays.sort(nums);
        int size= sum/k;

        if (nums[nums.length - 1] > size) {
            return false;
        }

        boolean[] visited= new boolean[nums.length];

        return helper(nums, k, size,size,visited, nums.length-1);

    }

    public boolean helper( int[] nums , int k, int cursum,int target, boolean[] visited, int startIndex){

        if(k==1){
            return true;
        }

        if(cursum==0){
           return  helper(nums, k-1, target, target, visited, nums.length-1 );
        }

        for(int i=startIndex; i>=0;i--){
            if(!visited[i] && cursum-nums[i]>=0){
                 visited[i]=true;
                 if(helper(nums, k, cursum-nums[i], target, visited,i-1 )){
                    return true;
                 }
                 visited[i]=false;

                while (i > 0 && nums[i] == nums[i - 1]) {
                    i--;
                }
                if (cursum == target) {
                    return false;
                }
            }
        }
       return false;
    }
}