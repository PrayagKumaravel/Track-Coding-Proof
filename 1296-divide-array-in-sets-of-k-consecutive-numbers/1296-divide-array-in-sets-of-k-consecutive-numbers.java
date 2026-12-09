class Pair{
    int val;
    int freq;
    public Pair(int val,int freq){
        this.val=val;
        this.freq=freq;
    }
}
class Solution {
    public boolean isPossibleDivide(int[] nums, int k) {
        //greedy -> sort the data , take uinque consectutive, if i have taken x, then in same grup i can t take x, so push it into some queue which hold cant take elemens ot taken ones.
        //why sorting -> taking min at every point becuase consecutuive elemnts are in increasing order, which is consecutively taking the minimum..
        //instead of sorting i can use min heaps which is best to use, becuas eusing sorting will make the implemntation tough becuase of pointers managem,ent
        PriorityQueue<Pair> pr=new PriorityQueue<>((a,b)->Integer.compare(a.val,b.val));
        HashMap<Integer,Integer> hr=new HashMap<>();
        Queue<Pair> used=new LinkedList<>();
        for(int x:nums){
            if(hr.containsKey(x)){
                hr.put(x,hr.get(x)+1);
            }
            else{
                hr.put(x,1);
            }
        }
        for(int x:hr.keySet()){
            pr.offer(new Pair(x,hr.get(x)));
        }
        int count=0;
        int prev=pr.peek().val-1;//inital prev for 0th element comparesion..since it must be true, im taking oth element and -1 is prev
        while(!pr.isEmpty()){
            count++;
            Pair curr=pr.poll();
            if(curr.freq-1>0){
                used.offer(new Pair(curr.val,curr.freq-1));
            }
            if(curr.val-1!=prev){
                return false;
            }
            if(count==k){
                count=0;
                //for the upcoming group the used changes to unused ones
                //so revert it back to heap
                while(!used.isEmpty()){
                    pr.offer(used.poll());
                }
                if(!pr.isEmpty()){
                    prev=pr.peek().val-1;//since for new group the 0th elemnt shuld pass prev checking test, im assuming prev as 0th -1 so that ,0th can pass the prev consectuve checktest
                }
            }
            else{
                prev=curr.val;
            }
        }
        return count==0;
    }
}