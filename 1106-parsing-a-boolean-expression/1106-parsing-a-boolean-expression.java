class Solution {
    public boolean parseBoolExpr(String expression) {
        
       Stack<Character> st= new Stack<>();

       for(int i=0;i<expression.length();i++){
            char ch= expression.charAt(i);
            if(ch==','){
                continue;
            }
            else if(ch ==')'){

                List<Character> list= new ArrayList<>();

                while(st.peek() !='('){
                    list.add(st.pop());
                }
                st.pop();
                char op=st.pop();
               st.push(helper(list, op));
            }
            else{
                st.push(ch);
            }
       }

       return st.pop()=='t'? true:false;
    }

    public char helper(List<Character> list, char op){
          
          if(op=='&'){
            for(int i=0;i<list.size();i++){
                if(list.get(i).equals('f')){
                    return 'f';
                }
            }
            return 't';
          }
          else if(op=='|'){
            for(int i=0;i<list.size();i++){
                if(list.get(i).equals('t')){
                    return 't';
                }
            }
            return 'f';
          }
          else if(op=='!'){
            if(list.get(0)=='t'){
                return 'f';
            }
            else{
                return 't';
            }
          }

          return 't';
    }
}