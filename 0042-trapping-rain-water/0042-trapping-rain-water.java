class Solution {
    public int trap(int[] height) {
        if(height.length == 1 || height.length == 0)
            return 0;
        int[] prevLargest = new int[height.length];
        int[] nextLargest = new int[height.length];

        Deque<Integer> st = new ArrayDeque<>();
        int res = 0;
        for(int i = 0; i < height.length; i++){
            if(st.isEmpty())
                st.push(-1);
            if(st.peek() < height[i]){
                st.push(height[i]);
                prevLargest[i] = -1;
            }
            else
                prevLargest[i] = st.peek();
        }
        st.clear();
          for(int i = height.length - 1; i >= 0; i--){
            if(st.isEmpty())
                st.push(-1);
            if(st.peek() < height[i]){
                st.push(height[i]);
                nextLargest[i] = -1;
            }
            else
                nextLargest[i] = st.peek();
        }

        for(int i = 0; i < height.length; i++){
            if(nextLargest[i] != -1 && prevLargest[i] != -1){
                res += Math.abs(Math.min(prevLargest[i], nextLargest[i]) - height[i]);
            }
        }
        return res;
    }
}