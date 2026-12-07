class StockSpanner {
    Deque<Integer[]> st;
    public StockSpanner() {
        st = new ArrayDeque<Integer[]>();
    }
    
    public int next(int price) {
            int span = 1;
            while(!this.st.isEmpty() && price >= this.st.peek()[0]){
                Integer[] ele = this.st.pop();
                
                span += ele[1];
            }
            
            this.st.push(new Integer[]{
                price,
                span
            });
            
            return span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */