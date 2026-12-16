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
    //
    TreeNode dummy=new TreeNode(-1);
    TreeNode temp=dummy;
    public void flatten(TreeNode root) {
        if(root==null){
            return;
        }
        temp.right=root;
        temp=root;
        TreeNode left=root.left;
        root.left=root.right;
        root.right=left;
        flatten(root.right);
        left=root.left;
        root.left=null;
        flatten(left);
    }
}