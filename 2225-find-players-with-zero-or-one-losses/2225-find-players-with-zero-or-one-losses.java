class Solution {
    public List<List<Integer>> findWinners(int[][] matches) {
       HashMap<Integer, Integer> loss = new HashMap<>();

       for(int i=0; i<matches.length;i++){
           loss.put(matches[i][1], loss.getOrDefault(matches[i][1], 0)+1);
       }

       List<Integer> won= new ArrayList<>();
       List<Integer> lostone= new ArrayList<>();

       for (int i = 0; i < matches.length; i++) {
            int winner = matches[i][0];
            if (!loss.containsKey(winner)) {
                won.add(winner);
                loss.put(winner, 2); 
            }
        }

        for (int player : loss.keySet()) {
            if (loss.get(player) == 1) {
                lostone.add(player);
            }
        }

       Collections.sort(won);
       Collections.sort(lostone);

       return Arrays.asList(won, lostone);
    }
}