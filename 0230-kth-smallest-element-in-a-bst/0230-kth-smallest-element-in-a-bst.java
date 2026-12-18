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
    int j;
    public int kthSmallest(TreeNode root, int k) {
        j=k;
        return finder(root).val;
    }
    public TreeNode finder(TreeNode root){
        if(root==null){
            return null;
        }
        TreeNode left=finder(root.left);
        if(left!=null){
            return left;
        }
        j--;
        if(j==0){
            return root;
        }
        return finder(root.right);
    }
}