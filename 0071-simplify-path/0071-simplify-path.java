class Solution {
    public String simplifyPath(String path) {
        Stack<String> st= new Stack<>();

        String[] parts= path.split("/");

        for(String str:parts){
            if(str.isEmpty() || str.equals(".")){
                continue;
            }
            else if(str.equals("..")){
                if (!st.isEmpty()) {
                    st.pop();
                }
            }
            else{
                st.push(str);
            }
        }

        StringBuilder sb= new StringBuilder();

        for(String d: st){
            sb.append("/").append(d);
        }

        return (sb.length()==0)? "/": sb.toString();
    }
}