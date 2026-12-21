class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> list= new ArrayList<>();

        for(int i=0;i<words.length;i++){

            int[] wor= new int[26];
            int[] pat= new int[26];
            boolean toadd= true;
            String str= words[i];
            for(int j=0;j<pattern.length();j++){
                int a= str.charAt(j)-'a';
                int b= pattern.charAt(j)-'a';

                if(wor[a] !=pat[b]){
                    toadd=false;
                    break;
                }
                wor[a]=j+1;
                pat[b]=j+1;
            }
            if(toadd){
                list.add(str);
            }
        }

        return list;
    }
}