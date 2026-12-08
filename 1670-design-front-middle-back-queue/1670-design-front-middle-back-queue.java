class FrontMiddleBackQueue {
    Deque<Integer> q;
    public FrontMiddleBackQueue() {
        q= new ArrayDeque<>();
    }
    
    public void pushFront(int val) {
        q.addFirst(val);
    }
    
    public void pushMiddle(int val) {
        int n = q.size();
        int mid = n/2;
        
        for (int i=0; i<mid; i++) {
            q.offerLast(q.removeFirst());
        }
        q.offerLast(val);
        
        for (int i=mid; i<n; i++) {
            q.offerLast(q.removeFirst());
        }

    }
    
    public void pushBack(int val) {
        q.offerLast(val);
    }
    
    public int popFront() {
        return q.isEmpty()? -1 : q.removeFirst();
    }
    
    public int popMiddle() {
        if (q.isEmpty()) return -1;
        
        int n= q.size();
        int mid= (n-1)/2;
        
        for (int i=0; i<mid; i++) {
            q.offerLast(q.removeFirst());
        }
        
        int ans = q.removeFirst();
    
        for (int i=mid+1; i<n; i++) {
            q.offerLast(q.removeFirst());
        }
        
        return ans;
    }
    
    public int popBack() {

        return q.isEmpty()? -1 : q.removeLast();
    }
}

/**
 * Your FrontMiddleBackQueue object will be instantiated and called as such:
 * FrontMiddleBackQueue obj = new FrontMiddleBackQueue();
 * obj.pushFront(val);
 * obj.pushMiddle(val);
 * obj.pushBack(val);
 * int param_4 = obj.popFront();
 * int param_5 = obj.popMiddle();
 * int param_6 = obj.popBack();
 */