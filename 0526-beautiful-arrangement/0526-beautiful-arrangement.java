class Solution {
    int count=0;
    public int countArrangement(int n) {

       boolean[] visited= new boolean[n+1];
       helper(1, n, visited);
       return count;
    }
    public void helper(int length, int n, boolean[] visited){

        if(length>n){
            count++;
            return;
        }

        for(int i=1;i<=n;i++){
               if(!visited[i] && (i%length==0 || length%i==0)){
                   visited[i]=true;
                   helper(length+1, n, visited);
                   visited[i]=false;
               }
        }

        
    }
}