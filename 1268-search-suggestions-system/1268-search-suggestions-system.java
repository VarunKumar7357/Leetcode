class Solution {

    private class TrieNode{
        TrieNode[] children= new TrieNode[26];
        List<String> sugg= new ArrayList<>(); 
    }
    private final TrieNode root= new TrieNode();

    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        List<List<String>> res= new ArrayList<>();
        Arrays.sort(products);

        for(String word: products){
            insert(word);
        }
        TrieNode cur=root;

        for(char ch: searchWord.toCharArray()){
              if(cur != null){
                cur=cur.children[ch-'a'];
              }
              if(cur==null){
                res.add(new ArrayList<>());
              }
              else{
                res.add(cur.sugg);
              }
        }
        return res;
    }

    public void insert(String word){
        TrieNode cur= root;

        for(char ch: word.toCharArray()){
            int a= ch-'a';
            if(cur.children[a]==null){
                cur.children[a]= new TrieNode();
            }    
            cur=cur.children[a];
            if(cur.sugg.size()<3){
                cur.sugg.add(word);
            }
        }
    }

    public boolean check(String s){
            TrieNode cur= root;

        for(char ch: s.toCharArray()){
            int a= ch-'a';
            if(cur.children[a]==null){
                return false;
            }    
            cur=cur.children[a];
        }
        return true;
    }
}