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
    public List<Integer> inorderTraversal(TreeNode root) {
        Stack<TreeNode> pr=new Stack<>();
        List<Integer> ans=new ArrayList<>();
        while(!pr.isEmpty() || root!=null){
            while(root!=null){
                pr.push(root);
                root=root.left;
            }
            root=pr.pop();
            ans.add(root.val);
            root=root.right;//go deep left, take root, go one step right...then sgain go deepleft from that point..which is through loopings
        }
        return ans;
    }
}