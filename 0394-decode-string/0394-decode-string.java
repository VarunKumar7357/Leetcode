class Solution {
    public String decodeString(String s) {
        Stack<Integer> count= new Stack<>();
        Stack<StringBuilder> strs= new Stack<>();
        
        StringBuilder current= new StringBuilder();
        int k=0;

        for(char c: s.toCharArray()){
            if(Character.isDigit(c)){
                k=k*10+(c-'0');
            }
            else if(c=='['){
                count.push(k);
                strs.push(current);
                current= new StringBuilder();
                k=0;
            }
            else if(c==']'){
                StringBuilder decode= strs.pop();
                int rcount= count.pop();

                for(int i=0;i<rcount;i++){
                     decode.append(current);
                }
                current=decode;
            }
            else{
                current.append(c);
            }
        }
        return current.toString();
    }
}