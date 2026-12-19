class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {

        if(ransomNote.length() > magazine.length()){
            return false;
        }
        int[] ran= new int[26];
        int[] mag= new int[26];

        for(char ch: ransomNote.toCharArray()){
             int a= ch-'a';
             ran[a]+=1;
        }

        for(char ch: magazine.toCharArray()){
             int a= ch-'a';
             mag[a]+=1;
        }

        for(int i=0;i<26;i++){
             if(mag[i]<ran[i]){
                return false;
             }
        }

        return true;
    }
}