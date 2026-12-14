/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Pair{
    TreeNode node;
    int i;
    int j;
    public Pair(TreeNode node,int i,int j){
        this.node=node;
        this.i=i;
        this.j=j;
    }
}
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        //columnwise -> rowwise -> sorted data
        //to travel column wse , sort it, for rowsie sort it..so treemap stores elemnts in sorted order based on key
        List<List<Integer>> ans=new ArrayList<>();
        Queue<Pair> q=new LinkedList<>();
        TreeMap<Integer,TreeMap<Integer,PriorityQueue<Integer>>> pr=new TreeMap<>();
        if(root!=null){
            q.offer(new Pair(root,0,0));
        }
        while(!q.isEmpty()){
            
            int n=q.size();
            for(int k=0;k<n;k++){
                Pair curr=q.poll();
                int i=curr.i;
                int j=curr.j;
                TreeNode node=curr.node;
                TreeMap<Integer,PriorityQueue<Integer>> rows=new TreeMap<>();
                PriorityQueue<Integer> pq=new PriorityQueue<>();
                if(pr.containsKey(j)){
                    //column present
                    rows=pr.get(j);
                    if(rows.containsKey(i)){
                        pq=rows.get(i);
                        
                    }
                    pq.offer(node.val);
                    rows.put(i,pq);
                }
                else{
                    pq.offer(node.val);
                    rows.put(i,pq);
                }
                pr.put(j,rows);
                if(node.left!=null){
                    q.offer(new Pair(node.left,i+1,j-1));
                }
                if(node.right!=null){
                    q.offer(new Pair(node.right,i+1,j+1));
                }
            }
        }
        for(TreeMap<Integer,PriorityQueue<Integer>> colvalues:pr.values()){
            List<Integer> temp=new ArrayList<>();
            for(PriorityQueue<Integer> pq:colvalues.values()){
                while(!pq.isEmpty()){
                    temp.add(pq.poll());
                }
            }
            ans.add(temp);
        }
        return ans;
    }
}