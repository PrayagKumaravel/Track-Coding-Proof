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
    Stack<TreeNode> pr=new Stack<>();
    public int kthSmallest(TreeNode root, int k) {
        TreeNode ans=null;
        while(k>0){
            ans=next(root);
            root=ans.right;
            k--;
        }
        return ans.val;
        
    }
    public TreeNode next(TreeNode root){
        if(root==null && pr.isEmpty()){
            return null;
        }
        while(root!=null){
            pr.push(root);
            root=root.left;
        }
        return pr.pop();
    }
}