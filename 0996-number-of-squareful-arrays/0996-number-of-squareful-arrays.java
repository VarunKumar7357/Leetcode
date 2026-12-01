class Solution {
    int count=0;
    public int numSquarefulPerms(int[] nums) {
        Arrays.sort(nums);
        boolean[] visited= new boolean[nums.length];
        helper(visited,0,-1, nums);
        return count;
    }

    public void helper(boolean[] visited,int placed,int prev, int[] nums){
        if(placed == nums.length){
            count++;
            return;
        }

        for(int i=0;i<nums.length;i++){
            if (visited[i]) {
                continue;
            }

            if (i > 0 && nums[i] == nums[i - 1] && !visited[i - 1]) {
                continue;
            }
            
            if(placed==0 || isPerfectSquare(prev+nums[i])){
                visited[i]=true;
                helper(visited,placed+1, nums[i], nums);
                visited[i]=false;
            }
        }
    }
    public boolean isPerfectSquare(int num){
        long sqrt = (long) Math.sqrt(num);
        return sqrt * sqrt == num;
    }
}