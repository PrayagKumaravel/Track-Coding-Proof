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
        Queue<Pair> q=new LinkedList<>();
        boolean[][] visited=new boolean[grid.length][grid.length];
        int n=grid.length;
        if(grid[n-1][n-1]==1){
            return -1;
        }
        if(grid[0][0]==0){
            q.offer(new Pair(0,0,1));
            visited[0][0]=true;
        }
        while(!q.isEmpty()){
            Pair curr=q.poll();
            int dis=curr.dis;
            int i=curr.i;
            int j=curr.j;
            if(i==grid.length-1 && j==grid.length-1){
                return dis;
            }
            if(i-1>=0){
                if(j-1>=0 && grid[i-1][j-1]==0 && !visited[i-1][j-1]){
                    q.offer(new Pair(i-1,j-1,dis+1));
                    visited[i-1][j-1]=true;
                }
                if(grid[i-1][j]==0 && !visited[i-1][j]){
                    q.offer(new Pair(i-1,j,dis+1));
                    visited[i-1][j]=true;
                }
                if(j+1<grid.length && grid[i-1][j+1]==0 && !visited[i-1][j+1]){
                    q.offer(new Pair(i-1,j+1,dis+1));
                    visited[i-1][j+1]=true;
                }
            }
            if(j+1<grid.length){
                if(i-1>=0 && grid[i-1][j+1]==0 && !visited[i-1][j+1]){
                    q.offer(new Pair(i-1,j+1,dis+1));
                    visited[i-1][j+1]=true;
                }
                if(grid[i][j+1]==0 && !visited[i][j+1]){
                    q.offer(new Pair(i,j+1,dis+1));
                    visited[i][j+1]=true;
                }
                if(i+1<grid.length && grid[i+1][j+1]==0 && !visited[i+1][j+1]){
                    q.offer(new Pair(i+1,j+1,dis+1));
                    visited[i+1][j+1]=true;
                }
            }
            if(i+1<grid.length){
                if(j-1>=0 && grid[i+1][j-1]==0 && !visited[i+1][j-1]){
                    q.offer(new Pair(i+1,j-1,dis+1));
                    visited[i+1][j-1]=true;
                }
                if(grid[i+1][j]==0 && !visited[i+1][j]){
                    q.offer(new Pair(i+1,j,dis+1));
                    visited[i+1][j]=true;
                }
                if(j+1<grid.length && grid[i+1][j+1]==0 && !visited[i+1][j+1]){
                    q.offer(new Pair(i+1,j+1,dis+1));
                    visited[i+1][j+1]=true;
                }
            }
            if(j-1>=0){
                if(i-1>=0 && grid[i-1][j-1]==0 && !visited[i-1][j-1]){
                    q.offer(new Pair(i-1,j-1,dis+1));
                    visited[i-1][j-1]=true;
                }
                if(grid[i][j-1]==0 && !visited[i][j-1]){
                    q.offer(new Pair(i,j-1,dis+1));
                    visited[i][j-1]=true;
                }
                if(i+1<grid.length && grid[i+1][j-1]==0 && !visited[i+1][j-1]){
                    q.offer(new Pair(i+1,j-1,dis+1));
                    visited[i+1][j-1]=true;
                }
            }
        }
        return -1;
    }
}