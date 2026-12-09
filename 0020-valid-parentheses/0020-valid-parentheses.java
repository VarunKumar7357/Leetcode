class Solution {
    public boolean isValid(String s) {
        Stack<Character> st= new Stack<>();

        for(char c: s.toCharArray()){
            if(c=='(' || c=='[' || c=='{'){
                st.push(c);
            }
            else{
                if(st.isEmpty()){
                    return false;
                }
                if(!isValid(c, st.peek())){
                       return false;
                }
                st.pop();
            }
        }
        if(!st.isEmpty()){
            return false;
        }
        else{
            return true;
        }
    }

    public boolean isValid(char c, char ch){
        if(ch=='(' && c==')'){
            return true;
        }
        else if(ch=='[' && c==']'){
            return true;
        }
        else if(ch=='{' && c=='}'){
            return true;
        }
        else{
            return false;
        }
    }
}