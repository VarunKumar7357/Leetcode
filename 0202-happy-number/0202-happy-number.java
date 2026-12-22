class Solution {
    public boolean isHappy(int n) {

         return helper( n, new HashSet<>());
         
    }

    public boolean helper( int n, HashSet<Integer>seen){
        if(n==1){
            return true;
        }

       if(!seen.add(n)){
            return false;
       }

       int sum=0;
       while(n>0){
        int d= n%10;
        sum+= d*d;
        n=n/10;
       }

       return helper(sum, seen);
        
    }
}