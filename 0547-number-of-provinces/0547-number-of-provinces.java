class Solution {
    public int findCircleNum(int[][] isConnected) {
        //group of cities directlkly or indiretly connnected
        int count=0;
        boolean[] visited=new boolean[isConnected.length];
        for(int i=0;i<isConnected.length;i++){
            if(!visited[i]){
                count++;
                dfs(isConnected,i,visited);
            }
        }
        return count;
    }
    public void dfs(int[][] isConnected,int v,boolean[] visited){
        visited[v]=true;
        for(int i=0;i<isConnected[v].length;i++){
            //v's neigbout is v index row elemnts colmn
            if(isConnected[v][i]==1 && !visited[i]){
                //lets say tyhere exista edge between v and i then if i is not visited i can go to ith
                dfs(isConnected,i,visited);
            }
        }
    }
}