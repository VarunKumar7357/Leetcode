class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        HashSet<Integer> set= new HashSet<>();
        int[] res= new int[A.length];
        int k=0;
        int count=0;
        for(int i=0;i<A.length;i++){
            set.add(A[i]);
            count=0;
            for(int j=0; j<=i;j++){
                if(set.contains(B[j])){
                  count++;
                }
            }
            res[k++]=count;
        }

        return res;
    }
}