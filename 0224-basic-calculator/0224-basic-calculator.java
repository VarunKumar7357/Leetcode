class Solution {
    public int calculate(String s) {
        return helper(0,s)[0];
    }

    public int[] helper(int j, String s){
        Stack<Integer> st= new Stack<>();
        char op='+';
        int cur=0;
        int i=j;

        while(i<s.length()){
            char ch= s.charAt(i);

               if(Character.isDigit(ch)){
                  cur= (cur*10)+(ch-'0');
               }
               else if(ch=='('){
                  int[] num= helper(i+1,s);
                  cur=num[0];
                  i=num[1];
               }
               else if(ch==')'){
                  st.push(op=='+'? cur:-cur);
                  break;
               }
               else if (ch =='+' || ch =='-') {
                st.push(op =='+'? cur :-cur);
                op =ch;
                cur =0;
            }
            i++; 
        }
        if (i ==s.length()) {
            st.push(op =='+' ? cur:-cur);
        }

        int sum =0;
        while (!st.isEmpty()) {
            sum += st.pop();
        }

        return new int[]{sum,i};
    }
}