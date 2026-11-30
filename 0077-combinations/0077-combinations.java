class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> combine(int n, int k) {
        res= new ArrayList<>();

        helper(1, n,k, new ArrayList<>());

        return res;
    }

    public void helper(int length, int n, int k, List<Integer> list){
        if(list.size()==k){
            res.add(new ArrayList<>(list));
            return;
        }

        for(int i=length;i<=n;i++){
            list.add(i);
            helper(i+1, n, k, list);
            list.remove(list.size()-1);
        }
    }
}