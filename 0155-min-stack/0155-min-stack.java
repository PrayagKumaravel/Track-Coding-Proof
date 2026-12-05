class MinStack {
    //concept-> storing min everytime along ewith it(elemnt)
    class Pair{
        int data;
        int min;
        public Pair(int data,int prev_min){
            this.data=data;
            this.min=Math.min(data,prev_min);//since new data can be minimum if this is less han p[rev minimum]
        }
    }
    Stack<Pair> pr=new Stack<>();
    public MinStack() {
        
    }
    
    public void push(int val) {
        if(pr.isEmpty()){
            pr.push(new Pair(val,val));
            return;
        }
        //since already some minimum exist-> now x pushed vcan be new miniumum,
        //so send prev_min to identitfy whetehr x van be minimum
        pr.push(new Pair(val,pr.peek().min));
    }
    
    public void pop() {
        pr.pop();
    }
    
    public int top() {
        return pr.peek().data;
    }
    
    public int getMin() {
        return pr.peek().min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */