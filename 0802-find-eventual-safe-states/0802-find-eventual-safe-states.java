class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        boolean[] visited=new boolean[graph.length];
        int[] path=new int[graph.length];
        int[] notsafe=new int[graph.length];
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            if(!visited[i]){
                dfs(i,graph,path,visited,notsafe);
            }
        }
        for(int i=0;i<notsafe.length;i++){
            if(notsafe[i]==0){
                ans.add(i);
            }
        }
        return ans;
    }
    public boolean dfs(int v,int[][] graph,int[] path,boolean[] visited,int[] notsafe){
        visited[v]=true;
        boolean flag=false;
        path[v]=1;
        for(int i=0;i<graph[v].length;i++){
            if(!visited[graph[v][i]]){
                boolean curr=dfs(graph[v][i],graph,path,visited,notsafe);
                flag|=curr;
                if(curr){
                    notsafe[v]=1;
                }
            }
            //visited and in samepath -> then ycle..if not not a cyale 
            else if(path[graph[v][i]]==1){
                notsafe[v]=1;
                flag|=true;
            }
            else if(notsafe[graph[v][i]]==1){
                flag|=true;
                notsafe[v]=1;
            }
        }
        path[v]=0;
        return flag;
    }
}