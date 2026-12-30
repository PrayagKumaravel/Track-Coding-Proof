class Pair{
    int i;
    int time;
    public Pair(int i,int time){
        this.i=i;
        this.time=time;
    }
}
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        //dijikstars + maximum out f all the answers after dijikstras

        List<List<int[]>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<times.length;i++){
            adj.get(times[i][0]-1).add(new int[]{times[i][1],times[i][2]});
        }
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->(Integer.compare(a.time,b.time)));
        pq.offer(new Pair(k,0));//node, min cost
        int[] ans=new int[n];
        Arrays.fill(ans,Integer.MAX_VALUE);
        while(!pq.isEmpty()){
            Pair curr=pq.poll();
            int i=curr.i;
            int time=curr.time;
            if(ans[i-1]==Integer.MAX_VALUE){
                ans[i-1]=time;
            }
            else{
                continue;
            }
            for(int j=0;j<adj.get(i-1).size();j++){
                //new cost < preexitsing then offer newcost to min heap
                if(time+adj.get(i-1).get(j)[1] < ans[adj.get(i-1).get(j)[0]-1]){
                    pq.offer(new Pair(adj.get(i-1).get(j)[0],time+adj.get(i-1).get(j)[1]));
                }
            }
        }
        int max=-1;
        for(int x:ans){
            if(x==Integer.MAX_VALUE){
                return -1;
            }
            max=Math.max(max,x);
        }
        return max;
    }
}