class Solution {
    List<String> list;
    public List<String> wordBreak(String s, List<String> wordDict) {
        int n= s.length();
        list= new ArrayList<>();
        HashSet<String> dict = new HashSet<>(wordDict);
        helper(0, s, new StringBuilder(), dict);
        return list;
    }

    public void helper(int start, String s, StringBuilder sb, HashSet<String> words){
        
         if(start==s.length()){
            list.add(sb.toString());
            return;
         }


        for(int i=start+1;i<= s.length();i++){
            String str= s.substring(start, i);
            if(words.contains(str)){
                int prevlen= sb.length();
                if(prevlen>0){
                     sb.append(" ");
                }
                  sb.append(s.substring(start,i));
                  helper(i, s, sb, words);
                  sb.setLength(prevlen);
            }
        }
    }
}