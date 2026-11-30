class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> combinationSum3(int k, int n) {
        res=new ArrayList<>();

        helper(1, k, n, new ArrayList<>());

        return res;
    }

    public void helper(int length, int k, int n, List<Integer> list){
        if(list.size()==k && n==0){
            res.add(new ArrayList(list));
            return;
        }
        
        if(list.size()>k && n<n){
            return;
        }

        for(int i=length; i<=9;i++){
            if(i>n){
                break;
            }
                  list.add(i);
                   helper(i+1, k, n-i,list );
                   list.remove(list.size()-1);
            
        }
    }
}