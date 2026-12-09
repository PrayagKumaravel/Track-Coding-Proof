class Pair{
    int val;
    int freq;
    public Pair(int val,int freq){
        this.val=val;
        this.freq=freq;
    }
}
class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        PriorityQueue<Pair> pr=new PriorityQueue<>((a,b)->Integer.compare(a.val,b.val));
        HashMap<Integer,Integer> hr=new HashMap<>();
        Queue<Pair> q=new LinkedList<>();
        for(int x:hand){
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
        int prev=pr.peek().val-1;
        int count=0;
        while(!pr.isEmpty()){
            count++;
            Pair curr=pr.poll();
            if(curr.freq-1>0){
                q.offer(new Pair(curr.val,curr.freq-1));
            }
            
            //once used in current group i cant use it again,so offer it to queue which store used ones
            if(curr.val-1!=prev){
                return false;
            }
            if(count==groupSize){
                count=0;
                while(!q.isEmpty()){
                    pr.offer(q.poll());
                }
                if(!pr.isEmpty()){
                    prev=pr.peek().val-1;
                }
                
            }
            else{
                prev=curr.val;
            }
        }
        return count==0;
    }
}