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
    static int low=0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        low=0;
        Map<Integer,Integer> pr=new HashMap<>();
        find(inorder,pr);
        return build(preorder,inorder,0,inorder.length-1,pr);
    }
    public TreeNode build(int[] preorder,int[] inorder,int inl,int inh,Map<Integer,Integer> pr){
        if(inh==inl){
            return new TreeNode(inorder[inl]);
        }
        if(inl>inh){
            low--;
            return null;
        }
        TreeNode root=new TreeNode(preorder[low]);
        int root_index=pr.get(preorder[low]);
        low++;
        root.left=build(preorder,inorder,inl,root_index-1,pr);
        low++;
        root.right=build(preorder,inorder,root_index+1,inh,pr);
        return root;
    }
    public void find(int[] inorder,Map<Integer,Integer> pr){
        for(int i=0;i<inorder.length;i++){
            pr.put(inorder[i],i);
        }
    }
}