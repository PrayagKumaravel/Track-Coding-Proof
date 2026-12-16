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
    int i=0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        //r l ri
        //l r ri
        //ith in preorder, find that ith in inorder...frame root, go left and move ith , next go right and move ith
        return build(inorder,preorder,0,inorder.length-1);
    }
    public TreeNode build(int[] inorder,int[] preorder,int low,int high){
        if(low>high){
            i--;
            return null;
        }
        int middle=locator(inorder,low,high,preorder[i]);
        TreeNode root=new TreeNode(inorder[middle]);
        i++;
        root.left=build(inorder,preorder,low,middle-1);
        i++;
        root.right=build(inorder,preorder,middle+1,high);
        return root;
    }
    public int locator(int[] inorder,int low,int high,int x){
        for(int i=low;i<=high;i++){
            if(inorder[i]==x){
                return i;
            }
        }
        return -1;
    }
}