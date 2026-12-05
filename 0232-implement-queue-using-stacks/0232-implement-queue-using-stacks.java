class MyQueue {
    //costiler push
    Stack<Integer> pr=new Stack<>();
    Stack<Integer> hr=new Stack<>();
    public MyQueue() {
        
    }
    
    public void push(int x) {
        while(!pr.isEmpty()){
            hr.push(pr.pop());
        }
        pr.push(x);
        while(!hr.isEmpty()){
            pr.push(hr.pop());
        }
    }
    
    public int pop() {
        return pr.pop();
    }
    
    public int peek() {
        return pr.peek();
    }
    
    public boolean empty() {
        return pr.isEmpty();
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