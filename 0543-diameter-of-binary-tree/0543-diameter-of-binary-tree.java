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
    int max=0;
    public int diameterOfBinaryTree(TreeNode root) {
        //max length between any two nodes
        //length = edges
        height(root);
        return max;
    }
    //if left subtree height = x, right =y then edges = x+y
    //there is possbility of answer ate every subtree root
    //so track max at every subtree
    public int height(TreeNode root){
        if(root==null){
            return 0;
        }
        int left=height(root.left);
        int right=height(root.right);
        max=Math.max(max,left+right);
        return Math.max(left,right)+1;
    }
}