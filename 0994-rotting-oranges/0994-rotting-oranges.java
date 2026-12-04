class Pair{
    int i;
    int j;
    int min;
    public Pair(int i,int j,int min){
        this.i=i;
        this.j=j;
        this.min=min;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        //0 -> empty
        // 1-> fresh 
        // 2 -> rotten 
        //infection spreading to neightbours per minute..like concentric circle 
        //perform muktisource bfs from alll rotten oranges simultaneously..why bfs -> exploring level wise givesoptimal time
        Queue<Pair> q=new LinkedList<>();
        int empty=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]==2){
                    q.offer(new Pair(i,j,0));
                    grid[i][j]=2;//2 -> made as rotten
                }
                else if(grid[i][j]==0){
                    empty++;
                }
            }
        }
        int count=0;
        int time=0;
        while(!q.isEmpty()){

            Pair curr=q.poll();
            int i=curr.i;
            int j=curr.j;
            time=Math.max(time,curr.min);
            count++;
            if(i+1<grid.length && grid[i+1][j]==1){
                q.offer(new Pair(i+1,j,curr.min+1));
                grid[i+1][j]=2;
            }
            if(j-1>=0 && grid[i][j-1]==1){
                q.offer(new Pair(i,j-1,curr.min+1));
                grid[i][j-1]=2;
            }
            if(i-1>=0 && grid[i-1][j]==1){
                q.offer(new Pair(i-1,j,curr.min+1));
                grid[i-1][j]=2;
            }
            if(j+1<grid[i].length && grid[i][j+1]==1){
                q.offer(new Pair(i,j+1,curr.min+1));
                grid[i][j+1]=2;
            }
        }
        return count+empty==(grid.length*grid[0].length)?time:-1;
    }
}