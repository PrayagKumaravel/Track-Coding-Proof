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
    int i;
    public TreeNode bstFromPreorder(int[] preorder) {
        //range vased preorder
        i=0;
        return build(preorder,Long.MIN_VALUE,Long.MAX_VALUE);
    }
    public TreeNode build(int[] preorder,long min,long max){
        if(i>=preorder.length){
            return null;
        }
        if(preorder[i]<min || preorder[i]>max){
            i--;
            return null;
        }
        TreeNode root=new TreeNode(preorder[i]);
        i++;
        root.left=build(preorder,min,root.val-1l);
        i++;
        root.right=build(preorder,root.val+1l,max);
        return root;
    }
}