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
    public int[][] updateMatrix(int[][] mat) {
        //i,j -> 0 then dis is 0, multisource bfs from 0-> is better to proceed..
        //why? perofming bfs from 0 gives the distmace between cells in a level wise fashion...and its bette to maintain
        Queue<Pair> q=new LinkedList<>();
        boolean[][] visited=new boolean[mat.length][mat[0].length];
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[i].length;j++){
                if(mat[i][j]==0){
                    q.offer(new Pair(i,j,0));
                    mat[i][j]=-1;
                    visited[i][j]=true;
                }
            }
        }
        int[][] ans=new int[mat.length][mat[0].length];
        
        while(!q.isEmpty()){
            Pair curr=q.poll();
            int i=curr.i;
            int j=curr.j;
            int dis=curr.dis;
            ans[i][j]=dis;
            if(i+1<mat.length && !visited[i+1][j]){
                visited[i+1][j]=true;
                q.offer(new Pair(i+1,j,dis+1));
            }
            if(j-1>=0 && !visited[i][j-1]){
                visited[i][j-1]=true;
                q.offer(new Pair(i,j-1,dis+1));
            }
            if(i-1>=0 && !visited[i-1][j]){
                visited[i-1][j]=true;
                q.offer(new Pair(i-1,j,dis+1));
            }
            if(j+1<mat[i].length && !visited[i][j+1]){
                visited[i][j+1]=true;
                q.offer(new Pair(i,j+1,dis+1));
            }
        }
        return ans;

    }
}