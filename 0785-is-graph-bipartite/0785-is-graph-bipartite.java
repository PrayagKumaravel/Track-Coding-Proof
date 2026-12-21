class Solution {
    public boolean isBipartite(int[][] graph) {
        int n=graph.length;
        int[] visited=new int[n];//since only n nodes are present.. and given one is adj list actually
        for(int i=0;i<n;i++){
            if(visited[i]!=0){
                continue;
            }
            if(!bfs(i,graph,visited)){
                return false;
            }
        }
        return true;
    }
    public boolean bfs(int v,int[][] graph,int[] visited){
        Queue<Integer> pr=new LinkedList<>();
        pr.offer(v);
        visited[v]=1;
        //1 2 
        while(!pr.isEmpty()){
            int x=pr.poll();
            //neightbors
            for(int i=0;i<graph[x].length;i++){
                if(visited[graph[x][i]]==0){
                    visited[graph[x][i]]=visited[x]==1?2:1;
                    pr.offer(graph[x][i]);
                }
                else if(visited[x]==visited[graph[x][i]]){//if viisted already...copmare parent and nightbor..if both same then return false
                    return false;
                }
            }
        }
        return true;
    }
}