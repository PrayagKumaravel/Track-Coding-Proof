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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        //l r ri
        //l ri r
        //in postorder, wprk from last...find that in order...then go right, then go left..on right and left going i--..on some base (null found) then the same has to be the root for next call...so if i go i-1 again i will wo one step front...so anyhow -1 will be performed..so better go back one step there i to i+1 and then make -1 on anither call
        HashMap<Integer,Integer> pr=new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            pr.put(inorder[i],i);
        }
        i=postorder.length-1;
        return build(inorder,postorder,0,inorder.length-1,pr);
    }
    public TreeNode build(int[] inorder,int[] postorder,int low,int high,HashMap<Integer,Integer> pr){
        if(low>high){
            i++;// now i-1 to i so next time i t i-1 
            return null;
        }
        TreeNode root=new TreeNode(postorder[i]);
        int mid=pr.get(postorder[i]);
        i--;
        root.right=build(inorder,postorder,mid+1,high,pr);
        i--;
        root.left=build(inorder,postorder,low,mid-1,pr);
        return root;
    }
}