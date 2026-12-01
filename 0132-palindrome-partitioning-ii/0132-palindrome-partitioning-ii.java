class Solution {
    int count=0;
    public int minCut(String s) {
        int n= s.length();
        Integer[] dp= new Integer[n];
       
       return helper(0,s,dp);

    }

    public int helper(int start, String s, Integer[] dp){

        int end= s.length()-1;

        if(start>=end || isPalindrome(s,start,end)){
            return 0;
        }

        if(dp[start]!=null){
            return dp[start];
        }

        int minCuts = Integer.MAX_VALUE;

        for(int i=start;i<end;i++){
            if(isPalindrome(s, start, i)){
                int cuts= 1+helper(i+1, s, dp);
                minCuts= Math.min(minCuts, cuts);
            }
        }
        return dp[start] = minCuts;
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }
        return true;
    }
}