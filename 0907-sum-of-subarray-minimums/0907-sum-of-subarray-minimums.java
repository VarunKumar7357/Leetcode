class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n= arr.length;
        long mod= 1000000007;
        int[] pse= pse(arr,n);
        int[] nse= nse(arr,n);
        long sum=0;
         for (int i = 0; i < n; i++) {
            long left = i-pse[i];
            long right = nse[i]-i;
            long con = (left * right % mod) * arr[i]%mod;
            sum = (sum + con)%mod;
        }
        return (int)sum;

    }

    public int[] nse(int[] arr ,int n){
        int[] nse= new int[n];
        Stack<Integer> st= new Stack<>();

        for(int i=n-1;i>=0;i--){

            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }

            nse[i]=st.isEmpty()? n:st.peek();
            st.push(i);
        }
        return nse;
    }

    public int[] pse(int[] arr, int n){
        int[] pse=new int[n];
        Stack<Integer> st= new Stack<>();

        for(int i=0; i<n;i++){
             while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                st.pop();
             }
             
            pse[i]= st.isEmpty()? -1:st.peek();

            st.push(i); 
        }

        return pse;
    }
}