class Pair{
    int x;
    int min;
    public Pair(int x,int min){
        this.x=x;
        this.min=min;
    }
}
class MinStack {
    Stack<Pair> pr;
    public MinStack() {
        pr=new Stack<>();
    }
    
    public void push(int value) {
        pr.push(new Pair(value,Math.min(getMin(),value)));
    }
    
    public void pop() {
        if(pr.isEmpty()){
            return;
        }
        pr.pop();
    }
    
    public int top() {
        if(pr.isEmpty()){
            return -1;
        }
        return pr.peek().x;
    }
    
    public int getMin() {
        if(pr.isEmpty()){
            return Integer.MAX_VALUE;
        }
        return pr.peek().min;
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