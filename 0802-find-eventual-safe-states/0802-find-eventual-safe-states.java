class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        boolean[] visited=new boolean[graph.length];
        boolean[] path=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!visited[i]){
                dfs(i,graph,visited,path);
            }
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            if(!path[i]){
                ans.add(i);
            }
        }
        return ans;
    }
    public boolean dfs(int v,int[][] graph,boolean[] visited,boolean[] pathvisited){
        visited[v]=true;
        pathvisited[v]=true;
        for(int i=0;i<graph[v].length;i++){
            int neighbor=graph[v][i];
            if(!visited[neighbor]){
                if(dfs(neighbor,graph,visited,pathvisited)){
                    return true;
                }
            }
            else if(pathvisited[neighbor]){
                return true;
            }
        }
        pathvisited[v]=false;
        return false;
    }
}