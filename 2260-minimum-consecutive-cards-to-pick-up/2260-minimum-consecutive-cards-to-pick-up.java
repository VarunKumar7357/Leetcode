class Solution {
    public int minimumCardPickup(int[] cards) {
        int min=100000;
        boolean dup= false;
        HashMap<Integer, Integer> map= new HashMap<>();

        for(int i=0;i<cards.length;i++){

            if(map.containsKey(cards[i])){
                int a= map.get(cards[i]);
                min= Math.min(min, i-a+1);
                dup=true;
            }
            map.put(cards[i], i);
        }

        return dup? min:-1;
    }
}