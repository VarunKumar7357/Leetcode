class Solution {
    public boolean makesquare(int[] matchsticks) {
        if(matchsticks==null || matchsticks.length<4){
            return false;
        }
        int sum=0;
        for(int i=0;i<matchsticks.length;i++){
            sum+=matchsticks[i];
        }
        int sq= sum/4;
        if(sum%4 !=0){
            return false;
        }
        Arrays.sort(matchsticks);
        if(matchsticks[matchsticks.length-1]>sq){
            return false;
        }
        boolean[] visited= new boolean[matchsticks.length];
        return helper(visited,matchsticks, sq,sq,matchsticks.length-1,4);

    }

    public boolean  helper(boolean[] visited, int[] match,int curtarget, int sidelength,int startIndex, int sidesleft){
            
            if(sidesleft==1){
                return true;
            }

            if(curtarget==0){
                return helper(visited, match, sidelength, sidelength, match.length-1, sidesleft-1);
            }


             for(int i=startIndex;i>=0;i--){
                if(!visited[i] && curtarget - match[i] >= 0){
                    visited[i]=true;
                    if(helper(visited, match,curtarget - match[i],sidelength, i-1,sidesleft)){
                           return true;
                    }
                    visited[i]=false;
                }
             }

             return false;
    }
    
}