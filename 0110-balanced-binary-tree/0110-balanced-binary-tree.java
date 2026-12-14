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
    public boolean isBalanced(TreeNode root) {
        //difference height of left and right subtreehas to be <=1
        return height(root)!=-1;//-1 -> false
    }
    //if i use height finding for root, then at every point of recursion i will get the height of left and right subtree...so insteafo finding fro every subtree thrugh every indipendemnc all, fiding height of root , comes from height of  subtrees..so just height of root findin is enoght to find height of every subtree
    public int height(TreeNode root){
        if(root==null){
            return 0;
        }
        int left=height(root.left);
        if(left==-1){
            return left;
        }
        int right=height(root.right);
        if(right==-1){
            return right;
        }
        if(Math.abs(left-right)>1){
            return -1;//represents false;
        }
        return Math.max(left,right)+1;
    }
}