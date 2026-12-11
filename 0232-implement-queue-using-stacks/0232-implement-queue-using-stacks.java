class MyQueue {
    Deque<Integer> st , st2 ;
    public MyQueue() {
        st = new ArrayDeque<>();
        st2 = new ArrayDeque<>();
    }
    
    public void push(int x) {
        st.push(x);
    }
    
    public int pop() {
        if(st.isEmpty())
            return -1;
        while(!st.isEmpty()){
            int val = st.pop();
            st2.push(val);
        }
        int value = st2.pop();
        while(!st2.isEmpty()){
            int val = st2.pop();
            st.push(val);
        }
        return value;
    }
    
    public int peek() {
        if(st.isEmpty())
            return -1;
        while(!st.isEmpty()){
            int val = st.pop();
            st2.push(val);
        }
        int value = st2.peek();
        while(!st2.isEmpty()){
            int val = st2.pop();
            st.push(val);
        }
        return value;
    }
    
    public boolean empty() {
        return st.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */