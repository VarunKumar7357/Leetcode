class Solution {
    public int minDeletions(String s) {
        int[] freq= new int[26];

        for(char ch: s.toCharArray()){
            freq[ch-'a']++;
        }

        HashSet<Integer> set= new HashSet<>();
        int count=0;
        for(int i=0;i<26;i++){
            while( freq[i] !=0 && set.contains(freq[i])){
                freq[i]--;
                count++;
            }
            set.add(freq[i]);
        }

      return count;
    }
}