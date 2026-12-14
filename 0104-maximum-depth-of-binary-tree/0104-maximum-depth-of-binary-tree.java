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
    public int maxDepth(TreeNode root) {
        return height(root);
    }
    public int height(TreeNode root){
        if(root==null){
            return 0;
        }
        //root height must be higher than left and right height
        //so root> max(left,right)
        //and root must be immediate higher so max(left,right)+1
        return Math.max(height(root.left),height(root.right))+1;
    }
}