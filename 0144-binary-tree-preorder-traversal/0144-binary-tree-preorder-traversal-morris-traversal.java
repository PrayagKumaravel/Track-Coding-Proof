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
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ans=new ArrayList<>();
        while(root!=null){
            ans.add(root.val);
            TreeNode left=root.left;
            while(left!=null && left.right!=null){
                left=left.right;
            }
            if(left!=null){
                left.right=root.right;
            }
            if(root.left!=null){
                root=root.left;
            }
            else{
                root=root.right;
            }
        }
        return ans;
    }
}