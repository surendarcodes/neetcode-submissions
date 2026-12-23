class MinStack {
    
    private Stack<Integer> stack;
    private Stack<Integer> minStack;
    
    public MinStack() {
        this.stack = new Stack<>();
        this.minStack = new Stack<>();
    }
    
    public void push(int val) {
        this.stack.push(val);
        if (this.minStack.isEmpty() || this.minStack.peek() >= val)
            this.minStack.push(val);
    }
    
    public void pop() {
        if (this.stack.isEmpty())
            return;
        
        int top = this.stack.pop();
        if (this.minStack.peek() == top)
            this.minStack.pop();
    }
    
    public int top() {
        return this.stack.peek();
    }
    
    public int getMin() {
        return this.minStack.peek();
    }
}
