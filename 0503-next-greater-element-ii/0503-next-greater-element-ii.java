class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Deque<Integer> st= new ArrayDeque<>();
        int[] f = new int[nums.length];
        Arrays.fill(f, -1);

        for(int i=0;i<nums.length*2;i++){
            int cur = nums[i % nums.length];
             
            while (!st.isEmpty() && nums[st.peek()] < cur) {
                f[st.pop()] = cur;
            }
            
            // Only push indices during the first pass
            if (i < nums.length) {
                st.push(i);
            }

        }

        return f;
    }
}