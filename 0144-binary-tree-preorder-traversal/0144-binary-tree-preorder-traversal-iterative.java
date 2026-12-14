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
        Stack<TreeNode> pr=new Stack<>();
        if(root!=null){
            pr.push(root);
        }
        List<Integer> ans=new ArrayList<>();
        while(!pr.isEmpty()){
            TreeNode curr=pr.pop();
            ans.add(curr.val);
            if(curr.right!=null){
                pr.push(curr.right);
            }
            if(curr.left!=null){
                pr.push(curr.left);
            }
        }
        return ans;
    }
}