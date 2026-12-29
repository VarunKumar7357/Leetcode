class MapSum {
    private class TrieNode{
        TrieNode[] children = new TrieNode[26];
        int sum=0;
    }

    private final TrieNode root;
    private final HashMap<String, Integer> map;
    public MapSum() {
        root= new TrieNode();
        map= new HashMap<>();
    }
    
    public void insert(String key, int val) {
        int delta= val-map.getOrDefault(key, 0);
        map.put(key, val);

        TrieNode cur= root;
        for(char ch: key.toCharArray()){
            int a= ch-'a';
            if(cur.children[a]==null){
                cur.children[a]=new TrieNode();
            }
            cur=cur.children[a];
            cur.sum+= delta;
        }
    }
    
    public int sum(String prefix) {
         TrieNode cur= root;
        for(char ch: prefix.toCharArray()){
            int a= ch-'a';
            if(cur.children[a]==null){
                return 0;
            }
            cur=cur.children[a];
        }
        return cur.sum;
    }
}

/**
 * Your MapSum object will be instantiated and called as such:
 * MapSum obj = new MapSum();
 * obj.insert(key,val);
 * int param_2 = obj.sum(prefix);
 */