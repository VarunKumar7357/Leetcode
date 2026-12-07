class FreqStack {
    private Map<Integer,Integer> freq;
    private Map<Integer,Stack<Integer>> group;
    int max;
    public FreqStack() {
      freq= new HashMap<>();
      group= new HashMap<>();
      max=0;
    }
    
    public void push(int val) {

        int f= freq.getOrDefault(val,0)+1;
        freq.put(val,f);

        if(f>max){
            max=f;
        }
        group.computeIfAbsent(f, z -> new Stack<>()).push(val);
    }
    
    public int pop() {
        Stack<Integer> maxStack = group.get(max);
        int val = maxStack.pop();
        
        freq.put(val,freq.get(val) - 1);
        
        if (maxStack.isEmpty()) {
            max--;
        }
        
        return val;

    }
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */