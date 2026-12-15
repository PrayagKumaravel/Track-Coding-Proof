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
class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        Queue<TreeNode> q=new LinkedList<>();
        if(root!=null){
            q.offer(root);
        }
        List<Integer> ans=new ArrayList<>();
        while(!q.isEmpty()){
            int n=q.size();
            TreeNode right=null;
            for(int i=0;i<n;i++){
                right=q.poll();
                if(right.left!=null){
                    q.offer(right.left);
                }
                if(right.right!=null){
                    q.offer(right.right);
                }
            }
            ans.add(right.val);
        }
        return ans;
    }
}