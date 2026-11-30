class Solution {
    List<Integer> res;
    public int subsetXORSum(int[] nums) {
        
        res= new ArrayList<>();
        
        set(0 , nums, new ArrayList());
        
        int result=0;
        for(int i=0;i< res.size();i++){
            result+=res.get(i);
        }
       return result;
    }

    public void set(int length, int[] nums, List<Integer> list){
          
          if(length== nums.length){
               res.add(listt(list));
               return ;
          }
          
          list.add(nums[length]);
          set( length+1, nums, list);
          list.remove(list.size()-1);
          set(length+1, nums, list);
    }

    public int listt(List<Integer> l){
        int sum=0;
         for(int i=0; i<l.size();i++){
             sum= sum^l.get(i);
         }

         return sum;
    }
}