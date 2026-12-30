class Solution {
    public String replaceWords(List<String> dictionary, String sentence) {
        StringBuilder sb= new StringBuilder();
        
        String[] sen= sentence.split(" ");
        int min=Integer.MAX_VALUE;
        HashSet<String> set= new HashSet<>(dictionary);
        for(String s: set){
           if(s.length()<min){
              min= s.length();
           }
        }

        for(String str: sen){
            if(str.length() >= min){
            for(int i=min;i<= str.length();i++){
                  if(set.contains(str.substring(0,i))){
                     sb.append(str.substring(0,i)).append(" ");
                     break;
                  }
                  else if(i==str.length()){
                      sb.append(str).append(" ");
                  }
            }
            }
            else{
                sb.append(str).append(" ");
            }
        }
        sb.setLength(sb.length()-1);

        return sb.toString();
    }
}