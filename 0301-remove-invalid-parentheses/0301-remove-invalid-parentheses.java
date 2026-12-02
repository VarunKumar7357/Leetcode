class Solution {
    public List<String> removeInvalidParentheses(String s) {
        List<String> ans= new ArrayList<>();
        Queue<String> que= new LinkedList<>();
        Set<String> visited= new HashSet<>();

        que.offer(s);
        visited.add(s);

        boolean found=false;

        while(!que.isEmpty()){

            int size= que.size();

            for(int i=0;i<size;i++){
                String current= que.poll();

                if(isValid(current)){
                      ans.add(current);
                      found=true;
                }
                if(found){
                    continue;
                }

                for(int j=0; j<current.length();j++){
                    char ch= current.charAt(j);
                    if(ch!='(' && ch!=')'){
                        continue;
                    }
                    String next=current.substring(0,j)+current.substring(j+1);

                    if(!visited.contains(next)){
                    visited.add(next);
                    que.offer(next);
                }

                }
            }
            if(found){
                break;
            }
        }
        return ans;

    }

    public boolean isValid( String current){
        int count=0;

        for(char ch: current.toCharArray()){
            if(ch=='('){
                count++;
            }
            else if(ch==')'){
                count--;
                if(count<0){
                    return false;
                }
            }
        }

        return count==0;
    }
    
}