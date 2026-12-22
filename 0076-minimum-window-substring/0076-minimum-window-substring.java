class Solution {
    public String minWindow(String s, String t) {
        if(t.length()>s.length()){
            return "";
        }
        TreeMap<Character, Integer> want= new TreeMap<>();
        TreeMap<Character, Integer> there= new TreeMap<>();
        
        for(char ch: t.toCharArray()){
            want.put(ch, want.getOrDefault(ch, 0)+1);
        }

        int left=0;
        int right=0;
        String str="";

        while(right<s.length()){
            char rightchar= s.charAt(right);
            there.put(rightchar, there.getOrDefault(rightchar, 0)+1);

            while(left<= right && helper(want, there)  ){
                if(str.isEmpty() || (right-left+1)<str.length()){
                    str= s.substring(left, right+1);
                }
                char leftchar= s.charAt(left);
                there.put(leftchar, there.get(leftchar)-1);
                if(there.get(leftchar)==0){
                    there.remove(leftchar);
                }
                left++;
                    
            }
            right++;
        }
        return str;
    }

    public boolean helper(TreeMap<Character, Integer> want, TreeMap<Character, Integer> there ){

        for(char ch: want.keySet()){
              if(there.getOrDefault(ch, 0) < want.getOrDefault(ch,0)){
                return false;
              }
        }
        return true;
    }
}