/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> ans=new ArrayList<>();
        dfs(target,ans,k);
        HashMap<TreeNode,TreeNode> pr=new HashMap<>();
        findparent(root,target,pr);
        TreeNode child=target;
        while(child!=root){
            TreeNode parent=pr.get(child);
            k--;
            if(k==0){
                ans.add(parent.val);
                break;
            }
            if(parent.left==child){
                dfs(parent.right,ans,k-1);
            }
            else{
                dfs(parent.left,ans,k-1);
            }
            child=parent;
        }
        return ans;
    }
    public void dfs(TreeNode root,List<Integer> ans,int k){
        if(root==null){
            return;
        }
        if(k==0){
            ans.add(root.val);
            return;
        }
        dfs(root.left,ans,k-1);
        dfs(root.right,ans,k-1);
    }
    public void findparent(TreeNode root,TreeNode target,HashMap<TreeNode,TreeNode> pr){
        if(root==null){
            return;
        }
        if(target==root){
            return;
        }
        TreeNode left=root.left!=null?root.left:null;
        TreeNode right=root.right!=null?root.right:null;
        if(left!=null){
            pr.put(left,root);
        }
        if(right!=null){
            pr.put(right,root);
        }
        findparent(root.left,target,pr);
        findparent(root.right,target,pr);
    }
}