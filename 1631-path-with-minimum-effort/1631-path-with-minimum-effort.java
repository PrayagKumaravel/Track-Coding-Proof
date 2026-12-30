class Pair{
    int effort;
    int i;
    int j;
    public Pair(int effort,int i,int j){
        this.effort=effort;
        this.i=i;
        this.j=j;
    }
}
class Solution {
    public int minimumEffortPath(int[][] heights) {
        //dijikstras with min(max)
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->{
            if(a.effort!=b.effort){
                return Integer.compare(a.effort,b.effort);
            }
            else{
                return Integer.compare(a.i,b.i);
            }
        });
        int n=heights.length;
        int m=heights[0].length;
        int[][] ans=new int[n][m];
        for(int i=0;i<n;i++){
            Arrays.fill(ans[i],Integer.MAX_VALUE);
        }
        int[] r={-1,0,1,0};
        int[] c={0,1,0,-1};
        pq.offer(new Pair(0,0,0));//for soource ans is 0// min effort 
        while(!pq.isEmpty()){
            Pair curr=pq.poll();
            int i=curr.i;
            int j=curr.j;
            int effort=curr.effort;
            if(ans[i][j]==Integer.MAX_VALUE){
                ans[i][j]=effort;
            }
            else{
                continue;
            }
            for(int k=0;k<4;k++){
                int row=i+r[k];
                int col=j+c[k];
                if(row>=0 && row<n && col>=0 && col<m){
                    int w=Math.abs(heights[row][col]-heights[i][j]);
                    int newcost=Math.max(effort,w);
                    pq.offer(new Pair(newcost,row,col));
                }
            }
        }
        return ans[n-1][m-1];
    }
}