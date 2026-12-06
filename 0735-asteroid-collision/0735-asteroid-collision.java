class Solution {
    public int[] asteroidCollision(int[] arr) {
        Deque<Integer> st = new ArrayDeque<>();
        int[] res;
        
        for(int i = 0; i < arr.length; i++){
            
            Boolean isSafe = true;
            Boolean isPushable = true;
            int ele = arr[i];
            while(!st.isEmpty() && signOf(arr[i]) == false && signOf(st.peek()) == true){
                if(Math.abs(st.peek()) == Math.abs(arr[i])){
                    st.pop();
                    isPushable = false;
                    break;
                }
                
                else if(Math.abs(st.peek()) < Math.abs(arr[i]))
                    st.pop();
                    
                else{
                    isPushable = false;
                    break;
                }
            }
            
            if(isPushable)
                st.push(arr[i]);
        }
       res = new int[st.size()];
       int i = res.length - 1; 
       for(int val : st){
            res[i--] = val;
       }
        return res;
        
    }
    
    private Boolean signOf(int num){
        Boolean res = false;
        res = num < 0 ? false : true;
        
        return res;
    }
    }