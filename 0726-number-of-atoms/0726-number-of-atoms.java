class Solution {
    public String countOfAtoms(String formula) {
      int n= formula.length();

      Deque<Map<String, Integer>> st= new ArrayDeque<>();
      st.push(new HashMap<>());
      int i=0;

      while(i<n){
        char ch= formula.charAt(i);

        if(ch=='('){
            st.push(new HashMap<>());
            i++;
        }
        else if(ch==')'){
             Map<String, Integer> innermap= st.pop();
             i++;
             int mul=0;
             while(i<n && Character.isDigit(formula.charAt(i))){
                mul=mul*10 +(formula.charAt(i)-'0');
                i++;
             }

             if(mul == 0) mul=1;

             Map<String, Integer> outermap= st.peek();
             for(String atom: innermap.keySet()){
                   outermap.put(atom, outermap.getOrDefault(atom, 0) + innermap.get(atom) * mul);
             }
        }
        else{
              int start = i;
                i++; 
                while (i < n && Character.isLowerCase(formula.charAt(i))) {
                    i++;
                }
                String atom =formula.substring(start, i);

                int count = 0;
                while (i < n && Character.isDigit(formula.charAt(i))) {
                    count = count * 10 + (formula.charAt(i) - '0');
                    i++;
                }
                if (count == 0) count = 1;

                Map<String, Integer> currMap = st.peek();
                currMap.put(atom, currMap.getOrDefault(atom, 0) + count);
        }
      }

        TreeMap<String, Integer> sortedMap = new TreeMap<>(st.pop());
        StringBuilder sb = new StringBuilder();
        for (String atom : sortedMap.keySet()) {
            sb.append(atom);
            int count = sortedMap.get(atom);
            if (count > 1) {
                sb.append(count); 
            }
        }
      
        return sb.toString();
   
      
    }

}