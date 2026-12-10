class Solution {
    public String removeOuterParentheses(String s) {
        Stack<Integer> st= new Stack<>();
        
        char[] ch= s.toCharArray();

        for(int i=0;i<s.length();i++){
            if(ch[i]=='('){
                st.push(i);
            }
            else{
                if(st.size()==1){
                    ch[st.peek()]='0';
                    ch[i]='0';
                }
                st.pop();
            }
        }
       
       StringBuilder sb= new StringBuilder();

       for(char c: ch){
            if(c=='0'){
                continue;
            }
            sb.append(c);
       }
       
       return sb.toString();
    }
}