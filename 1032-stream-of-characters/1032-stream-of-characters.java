class StreamChecker {
    private class TrieNode{
        TrieNode[] children= new TrieNode[26];
        boolean isEnd=false;
    }

    private final TrieNode root= new TrieNode();
    private final StringBuilder sb= new StringBuilder();
    private int maxwordlen=0;

    public StreamChecker(String[] words) {

        for(String str: words){
             TrieNode cur= root;
             for(int i=str.length()-1;i>=0;i--){
                 char ch= str.charAt(i);
                 int a= ch-'a';
                 if(cur.children[a]==null){
                    cur.children[a]=new TrieNode();
                 }
                 cur=cur.children[a];
             }
             cur.isEnd=true;
        }
    }
    
    public boolean query(char letter) {
        sb.append(letter);
        TrieNode cur= root;

        int minIndex= Math.min(0, sb.length()-maxwordlen);

        for(int i=sb.length()-1; i>=minIndex;i--){
                int idx= sb.charAt(i)-'a';
                cur=cur.children[idx];
                if(cur==null){
                    return false;
                }
                if(cur.isEnd){
                    return true;
                }
        }
        return false;

    }
}

/**
 * Your StreamChecker object will be instantiated and called as such:
 * StreamChecker obj = new StreamChecker(words);
 * boolean param_1 = obj.query(letter);
 */