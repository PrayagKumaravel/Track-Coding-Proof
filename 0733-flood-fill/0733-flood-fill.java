class Pair{
    int i;
    int j;
    public Pair(int i,int j){
        this.i=i;
        this.j=j;
    }
}
class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        //start from sr,sc and if nighboours are equal to original of sr,sc, make it to color
        //since source bfs or dfs
        Queue<Pair> q=new LinkedList<>();
        q.offer(new Pair(sr,sc));
        int original=image[sr][sc];
        image[sr][sc]=color;
        boolean[][] visited=new boolean[image.length][image[0].length];
        visited[sr][sc]=true;
        //maintain visited and inplace wont work..bausce what if the refernce for visired is also a element in mimage and its acgual orginal
        while(!q.isEmpty()){
            Pair curr=q.poll();
            int i=curr.i;
            int j=curr.j;
            if(i+1<image.length && image[i+1][j]==original && !visited[i+1][j]){
                q.offer(new Pair(i+1,j));
                image[i+1][j]=color;
                visited[i+1][j]=true;
            }
            if(j-1>=0 && image[i][j-1]==original && !visited[i][j-1]){
                q.offer(new Pair(i,j-1));
                image[i][j-1]=color;
                visited[i][j-1]=true;
            }
            if(i-1>=0 && image[i-1][j]==original && !visited[i-1][j]){
                q.offer(new Pair(i-1,j));
                image[i-1][j]=color;
                visited[i-1][j]=true;
            }
            if(j+1<image[i].length && image[i][j+1]==original && !visited[i][j+1]){
                q.offer(new Pair(i,j+1));
                image[i][j+1]=color;
                visited[i][j+1]=true;
            }
        }
        return image;
    }
}