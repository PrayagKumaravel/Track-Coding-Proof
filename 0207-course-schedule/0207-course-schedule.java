class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        int[] hash=new int[numCourses];
        for(int i=0;i<prerequisites.length;i++){
            int a=prerequisites[i][0];
            int b=prerequisites[i][1];
            hash[a]++;
            adj.get(b).add(a);
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<hash.length;i++){
            if(hash[i]==0){
                q.offer(i);
            }
        }
        int count=0;
        while(!q.isEmpty()){
            int v=q.poll();
            count++;

            for(int i=0;i<adj.get(v).size();i++){
                hash[adj.get(v).get(i)]--;
                if(hash[adj.get(v).get(i)]==0){//indegree becomes 0 , then all its parents has veen shot..so store into queue
                    q.offer(adj.get(v).get(i));
                }
            }
        }
        return count==numCourses;
    }
}