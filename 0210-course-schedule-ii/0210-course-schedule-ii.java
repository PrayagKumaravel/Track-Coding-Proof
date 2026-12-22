class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        int[] hash=new int[numCourses];
        for(int i=0;i<prerequisites.length;i++){
            int a=prerequisites[i][0];
            int b=prerequisites[i][1];
            //b -> a
            hash[a]++; //indegree for a
            //b -> a so go to b and store a..this shw b to a path
            adj.get(b).add(a);
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<hash.length;i++){
            if(hash[i]==0){
                q.offer(i);
            }
        }
        int i=0;
        int[] ans=new int[numCourses];
        while(!q.isEmpty()){
            int v=q.poll();
            ans[i]=v;
            i++;

            //reduce hash for neighbours sincethis node has been elimiated...its edges will also be dimnished
            for(int j=0;j<adj.get(v).size();j++){
                hash[adj.get(v).get(j)]--;
                if(hash[adj.get(v).get(j)]==0){//when hash becomes 0, now this is also valid to be into queue
                    q.offer(adj.get(v).get(j));
                }
            }
        }
        return i==numCourses?ans:new int[]{};
    }
}