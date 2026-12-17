class SnapshotArray {

    private class pair{
        int snap_id;
        int val;
        public pair(int snap_id, int val){
            this.snap_id= snap_id;
            this.val=val;
        }
    }
    
    private List<pair>[] history;
    private int snap_id;

    public SnapshotArray(int length) {
        history= new ArrayList[length];
        snap_id=0;
        for(int i=0;i<length;i++){
            history[i]= new ArrayList<>();
            history[i].add(new pair(0,0));
        }
    }
    
    public void set(int index, int val) {
       List<pair> list= history[index];

       if(list.get(list.size()-1).snap_id == snap_id){
           list.get(list.size()-1).val=val;
       }
       else{
          list.add(new pair(snap_id, val));
       }
    }
    
    public int snap() {
        return snap_id++;
    }
    
    public int get(int index, int snap_id) {
         List<pair> list= history[index];
         int left=0;  int right=list.size()-1;
         int ans=0;

         while(left<=right){
            int mid= left+(right-left)/2;

            if(list.get(mid).snap_id <= snap_id){
                ans=list.get(mid).val;
                left=mid+1;
            }
            else{
                right=mid-1;
            }

         }

         return ans;
    }
}

/**
 * Your SnapshotArray object will be instantiated and called as such:
 * SnapshotArray obj = new SnapshotArray(length);
 * obj.set(index,val);
 * int param_2 = obj.snap();
 * int param_3 = obj.get(index,snap_id);
 */