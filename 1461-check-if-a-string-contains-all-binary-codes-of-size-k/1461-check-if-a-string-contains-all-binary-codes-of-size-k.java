class Solution {
    public boolean hasAllCodes(String s, int k) {
        int n=1<<k;

        boolean[] ar= new boolean[(int)n];

        int left=0;
        int right=k-1;

        while(right<s.length()){
            int a= Integer.parseInt(s.substring(left, right+1),2);

            ar[a]=true;

            left++;
            right++;
        }

        for(int i=0;i<ar.length;i++){
            if(ar[i]==false){
                return false;
            }
        }

        return true;
    }
}