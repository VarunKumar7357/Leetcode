class Solution {

    Map<String, List<Integer>> list= new HashMap<>();
    public List<Integer> diffWaysToCompute(String expression) {
        
        if(list.containsKey(expression)){
            return list.get(expression);
        }
        
        List<Integer> res= new ArrayList<>();
        for(int i=0;i<expression.length();i++){
            char ch= expression.charAt(i);

               if(ch=='+' || ch=='-' || ch=='*'){
               List<Integer> left= diffWaysToCompute(expression.substring(0,i));
               List<Integer> right= diffWaysToCompute(expression.substring(i+1));

                for (int a : left) {
                    for (int b : right) {
                        if (ch == '+') res.add(a + b);
                        else if (ch == '-') res.add(a - b);
                        else if (ch == '*') res.add(a * b);
                    }
                }

               }
        }

        if(res.isEmpty()){
            res.add(Integer.parseInt(expression));
        }

        list.put(expression, res);
        return res;
    }
}