class MedianFinder {
    PriorityQueue<Integer> left;
    PriorityQueue<Integer> right;

    public MedianFinder() {
        left=new PriorityQueue<>(Collections.reverseOrder());
        right=new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        if(left.size()==0 && right.size()==0){
            left.offer(num);
            return;
        }
        if(left.size()==right.size()){
            if(num>left.peek()){
                right.offer(num);
                //left.offer(right.poll());
            }
            else{
                left.offer(num);
            }
        }
        else if(left.size()>right.size()){
            if(num<left.peek()){
                left.offer(num);
                right.offer(left.poll());
            }
            else{
                right.offer(num);
            }
        }
        else{
            if(num<=right.peek()){
                left.offer(num);
            }
            else{
                right.offer(num);
                left.offer(right.poll());
            }
        }
    }
    
    public double findMedian() {
        if(left.size()==right.size()){
            return (double)((double)((left.peek()+right.peek())))/2;
        }
        return left.size()>right.size()?(double)left.peek():(double)right.peek();
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */