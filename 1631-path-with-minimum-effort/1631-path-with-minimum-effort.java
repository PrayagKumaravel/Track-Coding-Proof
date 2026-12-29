class Pair{
    int max;
    int i;
    int j;
    public Pair(int max,int i,int j){
        this.max=max;
        this.i=i;
        this.j=j;
    }
}
class Solution {
    public int minimumEffortPath(int[][] heights) {
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->{
            if(a.max!=b.max){
                return Integer.compare(a.max,b.max);
            }
            else{
                return Integer.compare(a.i,b.i);
            }
        });
        int n=heights.length;
        int m=heights[0].length;
        int[][] distance=new int[n][m];
        for(int i=0;i<distance.length;i++){
            Arrays.fill(distance[i],Integer.MAX_VALUE);
        }
        pq.offer(new Pair(0,0,0));
        int[] r={-1,0,1,0};
        int[] c={0,1,0,-1};
        while(!pq.isEmpty()){
            Pair curr=pq.poll();
            int max=curr.max;
            int i=curr.i;
            int j=curr.j;
            if(distance[i][j]==Integer.MAX_VALUE){
                distance[i][j]=max;
            }
            else{
                continue;
            }
            for(int k=0;k<4;k++){
                int row=i+r[k];
                int col=j+c[k];
                if(row>=0 && row<n && col>=0 && col<m){
                    int absDiff=Math.abs(heights[row][col]-heights[i][j]);
                    pq.offer(new Pair(Math.max(max,absDiff),row,col));
                }
            }
        }
        return distance[n-1][m-1];
    }
}