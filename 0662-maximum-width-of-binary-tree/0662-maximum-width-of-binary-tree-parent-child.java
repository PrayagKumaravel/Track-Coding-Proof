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
    int index;
    public Pair(TreeNode node,int index){
        this.node=node;
        this.index=index;
    }
 }
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        Queue<Pair> q=new LinkedList<>();
        if(root!=null){
            q.offer(new Pair(root,0));
        }
        int max=0;
        while(!q.isEmpty()){

            int n=q.size();
            int first=-1;
            int last=-1;
            for(int i=0;i<n;i++){
                Pair pr=q.poll();

                if(i==0){
                    first=pr.index;
                }
                if(i==n-1){
                    last=pr.index;
                }
                //no else if since incase if i have n=1 then at 0th i nedd firsr and last to be updated

                TreeNode curr=pr.node;
                if(curr.left!=null){
                    q.offer(new Pair(curr.left,(2*pr.index)+1));
                }
                if(curr.right!=null){
                    q.offer(new Pair(curr.right,(2*pr.index)+2));
                }
            }
            max=Math.max(max,last-first+1);
        }
        return max;
    }
}