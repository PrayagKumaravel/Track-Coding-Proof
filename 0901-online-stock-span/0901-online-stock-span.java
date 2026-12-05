class Pair{
    int val;
    int i;
    public Pair(int val,int i){
        this.i=i;
        this.val=val;
    }
}
class StockSpanner {
    //monotonic decreasing stack
    // if peek < curr pop , peek==curr pop , peek>curr then peek is answer..theefore this shpws decrasing stack
    //5 4 3 is only possible from bottom to top
    int curr=0;
    Stack<Pair> pr;
    public StockSpanner() {
        //current to some prev (consecutive) basical;y untill i find prev greater-> prev price<=curr
        pr=new Stack<>();
    }
    
    public int next(int price) {
        while(!pr.isEmpty() && pr.peek().val<=price){
            pr.pop();
        }
        int ans=-1;
        if(!pr.isEmpty()){
            ans=curr-pr.peek().i;
        }
        else{
            ans=curr+1;
        }
        pr.push(new Pair(price,curr));
        curr++;
        return ans;

    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */