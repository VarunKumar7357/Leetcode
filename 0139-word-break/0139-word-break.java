class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> wordset= new HashSet<>(wordDict);

        int maxlen=0;
        for(String st: wordDict){
            maxlen= Math.max(maxlen, st.length());
        }
        int n= s.length();
        boolean[] dp= new boolean[s.length()+1];
        dp[0]=true;

        for(int i=1;i<=n;i++){

            for(int j=i-1;j>=Math.max(0,i-maxlen);j--){
                if(dp[j] && wordset.contains(s.substring(j,i))){
                    dp[i]=true;
                    break;
                }
            }
        }
        return dp[n];
    }
}