class Solution {
    public int isPrefixOfWord(String sentence, String searchWord) {
        String[] str= sentence.split(" ");
        int count=0;

        for(int i=0;i<str.length;i++){
              String s= str[i];
            if(s.startsWith(searchWord)){
                count=i+1;
                break;
            }
        }

        return count==0? -1:count;
    }
}