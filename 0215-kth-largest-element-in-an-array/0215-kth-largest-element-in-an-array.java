class Solution {
    public int findKthLargest(int[] nums, int k) {
        //store k largest seen so far, when size is already k and new comes in, then we need to poll out minimum among the incoming and esiting...so better check incoming<=min then ignore offering it since incoming is min, oher are k largest...or remove the min, since incmoning and existing elemnts other thanmin is k largest....always decide whether to remove min or not and decided about offering...
        //ex: 5,4,3,2,1 incoming 0 if 0<=min ignore polling and offering since 0 is min amoung existing and incoming, and the k largest are 1,2,3,4,5...if inomcing is 6 then 6<=min is flase...so the k largest is 2,3,4,5,6 so remove the min in exisiting which is 1.
        PriorityQueue<Integer> pr=new PriorityQueue<>();
        for(int x:nums){
            if(pr.size()<k){
                pr.offer(x);
            }
            else{//wehn size ==k
            //check if incomng <=min if so then already k largest are existing s no neeed to offer
            //if incoing > min then k largest are existing exceopt min and incoming, so remove min and offer incoming
                if(pr.peek()<x){//incoming > min, then min has to be removed and incomng has to be added
                    pr.poll();
                    pr.offer(x);
                }
            }
        }
        //why minheap is best fit, since deletion of min is required and to it efficiently min heap is only way -> logn
        return pr.poll();//since min heap top hold min, min among k elemnt sis kth largest
    }
}