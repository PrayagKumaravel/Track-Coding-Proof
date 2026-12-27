class Pair{
    int i;
    int j;
    int dis;
    public Pair(int i,int j,int dis){
        this.i=i;
        this.j=j;
        this.dis=dis;
    }
}
class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
           //bfs
        Queue<Pair> q=new LinkedList<>();
        int n=grid.length;
        if(grid[0][0]==1 || grid[n-1][n-1]==1){
            return -1;
        }
        q.offer(new Pair(0,0,1));
        boolean[][] visited=new boolean[n][n];
        int[] r={-1,-1,-1,0,1,1,1,0};
        int[] c={-1,0,1,1,1,0,-1,-1};
        while(!q.isEmpty()){
            Pair curr=q.poll();
            int i=curr.i;
            int j=curr.j;
            int dis=curr.dis;
            if(i==n-1 && j==n-1){
                return dis;
            }
            for(int k=0;k<8;k++){
                int row=i+r[k];
                int col=j+c[k];
                if(row>=0 && row<n && col>=0 && col<n && !visited[row][col] && grid[row][col]==0){
                    if(row==n-1 && col==n-1){
                        return dis+1;
                    }
                    q.offer(new Pair(row,col,dis+1));
                    visited[row][col]=true;
                }
            }
        }
        return -1;
    }
}