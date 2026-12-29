class Solution {
    public String longestWord(String[] words) {
        Arrays.sort(words);

        HashSet<String> set= new HashSet<>();
        String s="";

        for(String str: words){

            if(str.length()==1 || set.contains(str.substring(0,str.length()-1))){
                set.add(str);

                if(s.length()<str.length()){
                    s=str;
                }
            }
        }

        return s;

    }

   
}