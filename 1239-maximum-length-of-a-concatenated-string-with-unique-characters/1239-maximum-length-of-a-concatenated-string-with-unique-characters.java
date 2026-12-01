class Solution {
    int max=0;
    public int maxLength(List<String> arr) {
       
        helper(0, arr, new StringBuilder());

        return max;
    }

    public void helper(int length, List<String> arr, StringBuilder sb){
         max= Math.max(max, sb.length());

        for(int i=length;i<arr.size();i++){
             String str= arr.get(i);
             
             if(isValid(sb,str)){
                int prevlen=sb.length();
                sb.append(str);
                helper(i+1, arr, sb);
                sb.setLength(prevlen);
             }
             
        }
    }

    public boolean isValid(StringBuilder sb, String str){
        boolean[] seen= new boolean[26];

         for (int i =0; i <sb.length(); i++) {
            seen[sb.charAt(i)-'a'] =true;
        }

        for(int i=0;i<str.length();i++){
            if(seen[str.charAt(i)-'a']){
                return false;
            }
            seen[str.charAt(i)-'a']=true;
        }

        return true;
    }
}