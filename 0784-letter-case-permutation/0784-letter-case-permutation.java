class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> list= new ArrayList<>();

        helper(0,s,new StringBuilder(),list);

        return list;
    }

    public void helper(int length,String s, StringBuilder sb, List<String> list){
        if(length==s.length()){
            list.add(sb.toString());
            return;
        }
        
        char ch= s.charAt(length);

        if(Character.isDigit(ch)){
             sb.append(ch);
             helper(length+1, s, sb, list);
             sb.deleteCharAt(sb.length()-1);
        }
        else{
            sb.append(Character.toLowerCase(ch));
            helper(length+1, s, sb, list);
            sb.deleteCharAt(sb.length()-1);

            sb.append(Character.toUpperCase(ch));
            helper(length+1, s, sb, list);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}