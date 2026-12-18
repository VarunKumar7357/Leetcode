class SmallestInfiniteSet {
    int least;
    TreeSet<Integer> set;
    public SmallestInfiniteSet() {
        set= new TreeSet<>();
        least=1;
    }
    
    public int popSmallest() {
        if(!set.isEmpty()){
             return set.pollFirst();
        }

        return least++;
    }
    
    public void addBack(int num) {
        if(least> num){
            set.add(num);
        }
    }
}

/**
 * Your SmallestInfiniteSet object will be instantiated and called as such:
 * SmallestInfiniteSet obj = new SmallestInfiniteSet();
 * int param_1 = obj.popSmallest();
 * obj.addBack(num);
 */