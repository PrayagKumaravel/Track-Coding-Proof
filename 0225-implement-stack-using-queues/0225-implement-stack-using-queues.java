class MyStack {
    Queue<Integer> pr=new LinkedList<>();
    //costly push , wasy pop
    public MyStack() {
        
    }
    
    public void push(int x) {
        int n=pr.size();
        pr.offer(x);
        for(int i=0;i<n;i++){
            pr.offer(pr.poll());
        }
    }
    
    public int pop() {
        return pr.poll();
    }
    
    public int top() {
        return pr.peek();
    }
    
    public boolean empty() {
        return pr.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */