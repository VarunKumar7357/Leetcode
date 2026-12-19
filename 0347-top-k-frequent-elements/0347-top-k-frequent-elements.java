class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map= new HashMap<>();
        List<Integer>[] ar= new List[nums.length+1];

        for(int i=0;i<nums.length;i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }
        
        for(int i: map.keySet()){
            int a= map.get(i);
            if(ar[a]==null){
                ar[a] = new ArrayList<>();
            }
            ar[a].add(i);
        }

        int[] res= new int[k];
        int counter=0;

        for(int i=ar.length-1; i>=0 && counter<k ;i--){
            if(ar[i]!=null){
               for(Integer integer: ar[i]){
                     res[counter++]=integer;
               }
            }

        }

        return res;
       
    }
}