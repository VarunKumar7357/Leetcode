class Solution {
    public int maxScoreWords(String[] words, char[] letters, int[] score) {

        int[] freq = new int[26];

        for(char ch: letters){
            freq[ch-'a']++;
        }

        return backtrack(words, freq, score, 0);
    }

    public int backtrack(String[] words, int[] freq, int[] score, int index){
        if(index==words.length){
             return 0;
        }

        int maxScore= backtrack(words, freq, score, index+1);

        int currentWordScore = 0;
        boolean canForm = true;
        String str = words[index];

        for(char ch: str.toCharArray()){
            int a= ch-'a';
            freq[a]--;
            currentWordScore+=score[a];
            if(freq[a]<0){
                canForm= false;
            }
        }
        if (canForm) {
            maxScore = Math.max(maxScore, currentWordScore + backtrack(words, freq, score, index + 1));
        }

        for (char ch : str.toCharArray()) {
            freq[ch - 'a']++;
        }

        return maxScore;
    }
}