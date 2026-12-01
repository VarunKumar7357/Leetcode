class Solution {
    
    public int[] constructDistancedSequence(int n) {
      int[] arr= new int[(2*n)-1];
      boolean[] used= new boolean[n+1];

        backtrack(0,n,arr,used);
        return arr;
    }

    public boolean backtrack(int index, int n, int[] res, boolean[] used){
        
        if(index==res.length){
            return true;
        }
        if(res[index]!=0){
            return backtrack(index+1, n,res,used);
        }

        for(int i=n;i>=1;i--){

            if(used[i]){
                continue;
            }
            if(i==1){
                res[index]=1;
                used[i]=true;

                if(backtrack(index+1, n, res, used)){
                    return true;
                }

                res[index]=0;
                used[i]=false;
            }
            else{
                int secondIndex= index+i;
                if(secondIndex<res.length && res[secondIndex]==0){
                    res[index]=i;
                    res[secondIndex]=i;
                    used[i]=true;

                    if (backtrack(index+1, n, res,used)) {
                        return true; 
                    }
                    res[index]=0;
                    res[secondIndex]=0;
                    used[i]=false;
                }
            }
        }
        return false;
    }
}