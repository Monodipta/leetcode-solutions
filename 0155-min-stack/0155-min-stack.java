class MinStack {

    private Deque<int[]> stack;

    public MinStack() {
        stack=new ArrayDeque<>();
    }
    
    public void push(int value) {
        if(stack.isEmpty()){
            stack.push(new int[]{value,value});
        }else{
            int currentMin=Math.min(value,stack.peek()[1]);
            stack.push(new int[]{value,currentMin});
        }
    }
    
    public void pop() {
         if (!stack.isEmpty()) {
            stack.pop();
        }
    }
    
    public int top() {
         if (stack.isEmpty()) {
            return -1; // Prevents NullPointerException when empty
        }
        return stack.peek()[0];
    }
    
    public int getMin() {
         if (stack.isEmpty()) {
            return -1; // Prevents NullPointerException when empty
        }
        return stack.peek()[1];
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna