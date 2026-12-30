class Solution {
    private class TrieNode{
        TrieNode[] children = new TrieNode[10];
    }
    private final TrieNode root= new TrieNode();

    public int longestCommonPrefix(int[] arr1, int[] arr2) {

         for(int i=0;i<arr2.length;i++){
            String s= Integer.toString(arr2[i]);
            TrieNode cur= root;

            for(char ch: s.toCharArray()){
                 int a= ch-'0';
                 if(cur.children[a]==null){
                    cur.children[a]= new TrieNode();
                 }
                 cur=cur.children[a];
            }
         } 
        int max=0;

         for(int i=0;i<arr1.length;i++){
            String s= Integer.toString(arr1[i]);
            TrieNode cur= root;
            int z=0;

            for(char ch: s.toCharArray()){
                 int a= ch-'0';
                 if(cur.children[a]==null ){
                    break;
                 }
                 z++;
                 cur=cur.children[a];
            }
            max=Math.max(max, z);
         } 
         return max;
    }
}