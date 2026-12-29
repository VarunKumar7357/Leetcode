class Trie {
    private static class TrieNode{
     TrieNode[] children= new TrieNode[26];
     boolean isEnd=false;
    }
    private final TrieNode root;

    public Trie() {
       root= new TrieNode();
    }
    
    public void insert(String word) {
        TrieNode cur= root;

        for(char ch: word.toCharArray()){
            int a= ch-'a';
            if(cur.children[a]==null){
                cur.children[a]= new TrieNode();
            }
            cur=cur.children[a];
        }
        cur.isEnd=true;
    }
    
    public boolean search(String word) {
        TrieNode cur=root;
        for(char ch: word.toCharArray()){
            int a= ch-'a';
            if(cur.children[a]==null){
                return false;
            }
            cur=cur.children[a];
        }
        if(cur.isEnd){
            return true;
        }
        else{
            return false;
        }
    }
    
    public boolean startsWith(String prefix) {
        TrieNode cur=root;
        for(char ch: prefix.toCharArray()){
            int a= ch-'a';
            if(cur.children[a]==null){
                return false;
            }
            cur=cur.children[a];
        }
        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */