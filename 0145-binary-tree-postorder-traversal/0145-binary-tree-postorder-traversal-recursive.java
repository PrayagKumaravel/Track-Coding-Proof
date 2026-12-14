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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> pr=new ArrayList<>();
        dfs(root,pr);
        return pr;
    }
    public void dfs(TreeNode root,List<Integer> pr){
        if(root==null){
            return;
        }
        dfs(root.left,pr);
        dfs(root.right,pr);
        pr.add(root.val);
    }
}