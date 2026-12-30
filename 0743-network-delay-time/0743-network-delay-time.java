class Pair{
    int i;
    int cost;
    public Pair(int i,int cost){
        this.i=i;
        this.cost=cost;
    }
}
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
       //find min cost for all node and then take max out of answers\

       List<List<int[]>> adj=new ArrayList<>();
       for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
       }
       for(int i=0;i<times.length;i++){
        adj.get(times[i][0]).add(new int[]{times[i][1],times[i][2]});
       }

       PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->{
        if(a.cost!=b.cost){
            return Integer.compare(a.cost,b.cost);
        }
        else{
            return Integer.compare(a.i,b.i);
        }
       }); 

       int[] ans=new int[n+1];
       Arrays.fill(ans,Integer.MAX_VALUE);
       ans[0]=Integer.MIN_VALUE;
       pq.offer(new Pair(k,0));
       while(!pq.isEmpty()){
            Pair curr=pq.poll();
            int i=curr.i;
            int cost=curr.cost;

            if(ans[i]==Integer.MAX_VALUE){
                ans[i]=cost;
            }
            else{
                continue;
            }
            for(int j=0;j<adj.get(i).size();j++){
                if(cost+adj.get(i).get(j)[1]<ans[adj.get(i).get(j)[0]]){
                    pq.offer(new Pair(adj.get(i).get(j)[0],cost+adj.get(i).get(j)[1]));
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