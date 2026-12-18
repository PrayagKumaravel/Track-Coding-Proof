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
    Stack<TreeNode> hr=new Stack<>();

    public boolean findTarget(TreeNode root, int k) {
        TreeNode left=before(root);
        TreeNode right=after(root);
        while(left.val<right.val){
            if((left.val+right.val)==k){
                return true;
            }
            if((left.val+right.val)>k){
                right=after(right.left);
            }
            else{
                left=before(left.right);
            }
        }
        return false;
    }
    public TreeNode before(TreeNode root){
        if(root==null && pr.isEmpty()){
            return null;
        }
        while(root!=null){
            pr.push(root);
            root=root.left;
        }
        return pr.pop();
    }
    public TreeNode after(TreeNode root){
        if(root==null && hr.isEmpty()){
            return null;
        }
        while(root!=null){
            hr.push(root);
            root=root.right;
        }
        return hr.pop();
    }
}