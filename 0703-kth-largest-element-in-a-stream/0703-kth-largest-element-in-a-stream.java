class KthLargest {
    PriorityQueue<Integer> pr=new PriorityQueue<>();
    int k;
    public KthLargest(int k, int[] nums) {
        this.k=k;
        for(int x:nums){
            if(pr.size()<k){
                pr.offer(x);
            }
            else{
                if(x>pr.peek()){
                    pr.poll();
                    pr.offer(x);
                }
            }
        }
    }
    
    public int add(int val) {
        if(pr.size()<k){
            pr.offer(val);
            return pr.peek();
        }
        if(val>pr.peek()){
            //then incoming + existing exceot min islargest
            pr.poll();
            pr.offer(val);
        }
        return pr.peek();
        //if incoming < min, the already existing, = then already existinh, > then icnoing + existing excetpt min is answer
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */