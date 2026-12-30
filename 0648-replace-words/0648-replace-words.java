class Solution {
    private class TrieNode{
        TrieNode[] children = new TrieNode[26];
        String word;
    }

    private final TrieNode root= new TrieNode();

    public String replaceWords(List<String> dictionary, String sentence) {
        for(String word: dictionary){
            insert(word);
        }

        String[] sen= sentence.split(" ");
        StringBuilder sb= new StringBuilder();

        for(String str: sen){
           String s= find(str);
           sb.append(s).append(" ");
        }
        sb.setLength(sb.length()-1);
        return sb.toString();
    }

    public String find(String s){
        TrieNode cur= root;

        for(char ch: s.toCharArray()){
            if(cur.word !=null){
                return cur.word;
            }
            int a= ch-'a';
            if(cur.children[a]==null){
                return s;
            }
            cur=cur.children[a];
        }
        return cur.word !=null? cur.word: s;
    }

    public void insert(String word){
        TrieNode cur=root;

        for(char ch: word.toCharArray()){
              int a= ch-'a';
              if(cur.children[a]==null){
                  cur.children[a]=new TrieNode();
              }
              cur=cur.children[a];
        }
        cur.word=word;
    }
}