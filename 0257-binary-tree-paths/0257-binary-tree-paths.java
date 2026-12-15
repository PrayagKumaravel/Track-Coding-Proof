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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans=new ArrayList<>();
        dfs(root,ans,new StringBuilder());
        return ans;
    }
    public void dfs(TreeNode root,List<String> ans,StringBuilder temp){
        if(root==null){
            return;
        }
        if(root.left==null && root.right==null){
            ans.add(new StringBuilder(temp).toString()+""+root.val);
            return;
        }
        StringBuilder dummy=new StringBuilder(temp);
        dummy.append(root.val+"->");
        dfs(root.left,ans,dummy);
        dfs(root.right,ans,dummy);
    }
}