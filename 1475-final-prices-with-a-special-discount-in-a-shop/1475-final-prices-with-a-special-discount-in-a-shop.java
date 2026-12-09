class Solution {
    public int[] finalPrices(int[] prices) {
        int n= prices.length;

        int[] result= new int[n];
        Stack<Integer> st= new Stack<>();
        for(int i=0;i<n;i++){
            result[i]=prices[i];
        }

        for(int i=0;i<n;i++){

            while(!st.isEmpty() && prices[i]<=prices[st.peek()]){
                int idx= st.pop();

                result[idx]-=prices[i];
            }
            st.push(i);
        }
        return result;
    }
}