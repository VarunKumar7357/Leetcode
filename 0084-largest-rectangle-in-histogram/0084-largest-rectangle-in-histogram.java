class Solution {
    public int largestRectangleArea(int[] heights) {
        int n= heights.length;
        int[] lmax= lmaxx(heights, n);
        int[] rmax= rmaxx(heights,n);
        
       int maxarea = 0;
        for (int i = 0; i < n; i++) {
            int width = rmax[i] - lmax[i] - 1;
            int area = heights[i] * width;
            maxarea = Math.max(maxarea, area);
        }
        return maxarea;
    }

     public int[] rmaxx(int[] heights, int n){
        
        int[] nse= new int[n];
        Stack<Integer> st= new Stack<>();
          
          for(int i=n-1;i>=0;i--){
              while(!st.isEmpty() && heights[i]<= heights[st.peek()]){
                st.pop();
              }

              if(st.isEmpty()){
                  nse[i]=n;
              }
              else{
                nse[i]=st.peek();
              }

              st.push(i);
          }

          return nse;
    }

    public int[] lmaxx(int[] heights, int n){
        
        int[] pse= new int[n];
        Stack<Integer> st= new Stack<>();
          
          for(int i=0;i<n;i++){
              while(!st.isEmpty() && heights[i]<= heights[st.peek()]){
                st.pop();
              }

              if(st.isEmpty()){
                  pse[i]=-1;
              }
              else{
                pse[i]=st.peek();
              }

              st.push(i);
          }

          return pse;
    }
}