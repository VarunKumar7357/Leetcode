class WordFilter {
     
     private class TrieNode{
        TrieNode[] children = new TrieNode[27];
        int weight=-1;
     }

    private final TrieNode root= new TrieNode();

    public WordFilter(String[] words) {
        for(int i=0;i<words.length;i++){
            String str= words[i];
            int len= str.length();
            for(int j=0;j< len;j++){
                String key= str.substring(j)+"{"+str;
                  TrieNode cur= root;
            for(char ch: key.toCharArray()){
                int a= ch-'a';
                if(cur.children[a]==null){
                    cur.children[a]= new TrieNode();
                }
                cur=cur.children[a];
                cur.weight=i;
            }
            }
        }
    }
    
    public int f(String pref, String suff) {
        String key= suff+"{"+pref;
        TrieNode cur= root;

        for(char ch: key.toCharArray()){
            int a= ch-'a';
            if(cur.children[a]==null){
                return -1;
            }
            cur=cur.children[a];
        }
       return cur.weight;
    }
}

/**
 * Your WordFilter object will be instantiated and called as such:
 * WordFilter obj = new WordFilter(words);
 * int param_1 = obj.f(pref,suff);
 */