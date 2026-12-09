class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> st= new Stack<>();
        int n= num.length();
        for(int i=0;i<n;i++){

            while(!st.isEmpty() && k>0 && st.peek()-'0'> num.charAt(i)-'0'){
                st.pop();
                k--;
            }
            st.push(num.charAt(i));
        }

       while (k > 0 && !st.isEmpty()) {
            st.pop();
            k--;
        }

         StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.append(st.pop());
        }

        while (sb.length() > 0 && sb.charAt(sb.length() - 1) == '0') {
            sb.setLength(sb.length() - 1);
        }

        sb.reverse();

        return sb.length() == 0 ? "0" : sb.toString();
    }
}