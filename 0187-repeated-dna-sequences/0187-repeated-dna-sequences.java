class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        HashSet<String> seen= new HashSet<>();
        HashSet<String> repeated= new HashSet<>();

        int left=0;
        int right=9;

        while(right<s.length()){
            String str= s.substring(left, right+1);

            if(!seen.add(str)){
                repeated.add(str);
            }
            left++;
            right++;
        }
        return new ArrayList<>(repeated);
    }
}