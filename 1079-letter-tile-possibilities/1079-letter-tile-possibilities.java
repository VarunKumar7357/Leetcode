class Solution {

    HashSet<String> res;
    public int numTilePossibilities(String tiles) {
        res= new HashSet<>();
        boolean[] visited= new boolean[tiles.length()];
        helper(visited, tiles, new StringBuilder());
        return res.size();
    }
    public void helper(boolean[] visited, String tiles, StringBuilder sb){

        if(sb.length()>0){
            res.add(new String(sb.toString()));
        }

        for(int i=0; i<tiles.length();i++){

            if(!visited[i]){
                char ch= tiles.charAt(i);
                visited[i]=true;
                sb.append(ch);
                helper(visited, tiles, sb);
                sb.deleteCharAt(sb.length()-1);
                visited[i]=false;
            }

        }
    }
}