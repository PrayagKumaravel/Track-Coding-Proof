class Pair{
    int i;
    int price;
    int stop;
    public Pair(int i,int price,int stop){
        this.i=i;
        this.price=price;
        this.stop=stop;
    }
}
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        List<List<int[]>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<flights.length;i++){
            adj.get(flights[i][0]).add(new int[]{flights[i][1],flights[i][2]});
        }

        Queue<Pair> q=new LinkedList<>();
        q.offer(new Pair(src,0,-1));
        int[] ans=new int[n];
        Arrays.fill(ans,Integer.MAX_VALUE);
        while(!q.isEmpty()){
            Pair curr=q.poll();
            int i=curr.i;
            int price=curr.price;
            int stops=curr.stop;
            if(price>=ans[i]){
                continue;
            }
            ans[i]=Math.min(ans[i],price);
            if(stops==k){
                continue;
            }
            for(int j=0;j<adj.get(i).size();j++){
                int v=adj.get(i).get(j)[0];
                q.offer(new Pair(v,price+adj.get(i).get(j)[1],stops+1));
            }
        }
        return ans[dst]==Integer.MAX_VALUE?-1:ans[dst];
    }
}