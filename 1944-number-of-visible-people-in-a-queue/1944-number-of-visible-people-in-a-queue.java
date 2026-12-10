class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        Stack<Integer> st= new Stack<>();
        int n= heights.length;
        int[] nge= new int[n];

        for(int i=n-1;i>=0;i--){
           int count=0;
            while(!st.isEmpty() && heights[st.peek()]<=heights[i]){
                count++;
                 st.pop();
            }
            if(!st.isEmpty()){
                count++;
            }
            nge[i]=count;
            st.push(i);
        }
        return nge;
    }
}