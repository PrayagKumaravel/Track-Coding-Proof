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
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> pr=new LinkedList<>();
        if(root!=null){
            pr.offer(root);
        }
        List<List<Integer>> ans=new ArrayList<>();
        while(!pr.isEmpty()){
            List<Integer> temp=new ArrayList<>();//curr levelstorage
            int n=pr.size();//curr level size
            for(int i=0;i<n;i++){//why to ix, since on explorng current, i may insert two new which results in variable queue size and produces wrong result
                TreeNode curr=pr.poll();
                temp.add(curr.val);
                if(curr.left!=null){
                    pr.offer(curr.left);
                }
                if(curr.right!=null){
                    pr.offer(curr.right);
                }
            }
            ans.add(temp);
        }
        return ans;
    }
}