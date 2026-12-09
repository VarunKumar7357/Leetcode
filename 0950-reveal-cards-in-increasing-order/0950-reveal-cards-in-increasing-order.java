class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Deque<Integer> q= new ArrayDeque<>();
        Arrays.sort(deck);

        for(int i=0;i<deck.length;i++){
            q.offer(i);
        }
         
         int[] result=new int[deck.length];
        for(int i: deck){

            result[q.poll()]=i;

            if(!q.isEmpty()){
                q.offer(q.poll());
            }
        }
        return result;
    }
}