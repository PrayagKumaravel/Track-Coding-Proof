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
    public int countNodes(TreeNode root) {
        //since complete tree, the every level is filled except last level
        //last klevek amy or maynot be filled completely
        //nodes are aranged from left to right 
        //for perferct binary tree -> number of node is 2^h -1
        //so check whether left most and rightmost depth is ame is so obvipusly that level is sompletely filled so obvuiusly its perfect binary tree, so appy formula...no depth equal obvously three isnot  prefect boinary tree, so go for left and go for right..and return 1+left+right;...root+ left count+rght count
        int left=boundary(root,true);
        int right=boundary(root,false);
        if(left==right){//both subtree height is same , so perfect bianry tree return 2^h -1 as answer
        return (int)Math.pow(2,left)-1;
        }
        return 1+countNodes(root.left)+countNodes(root.right);
    }
    public int boundary(TreeNode root,boolean left){
        if(root==null){
            return 0;
        }
        if(left){
            return boundary(root.left,left)+1;
        }
        
        return boundary(root.right,left)+1;
    }
}