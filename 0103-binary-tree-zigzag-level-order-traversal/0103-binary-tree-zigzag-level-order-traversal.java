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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        Queue<TreeNode> q=new LinkedList<>();
        if(root!=null){
            q.offer(root);
        }
        boolean flag=false;
        while(!q.isEmpty()){
            int n=q.size();
            Integer[] arr=new Integer[n];
            for(int i=0;i<n;i++){
                TreeNode curr=q.poll();
                if(flag){
                    arr[n-i-1]=curr.val;
                }
                else{
                    arr[i]=curr.val;
                }
                if(curr.left!=null){
                    q.offer(curr.left);
                }
                if(curr.right!=null){
                    q.offer(curr.right);
                }
            }
            ans.add(Arrays.asList(arr));
            if(flag){
                flag=false;
            }
            else{
                flag=true;
            }
        }
        return ans;
    }
}