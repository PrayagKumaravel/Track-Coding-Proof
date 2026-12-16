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
        HashMap<TreeNode,TreeNode> pr=new HashMap<>();
        buildup(root,target,pr);
        List<Integer> ans=new ArrayList<>();
        dfs(target,ans,k);
        TreeNode child=target;
        //try going up and explore other end
        while(child!=root){
            TreeNode parent=pr.get(child);
            k--;//what if this k goes 0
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
    public void buildup(TreeNode root,TreeNode target,HashMap<TreeNode,TreeNode> pr){
        if(root==null){
            return;
        }
        if(root==target){
            return;
        }
        TreeNode left=root.left;
        TreeNode right=root.right;
        if(left!=null){
            pr.put(left,root);
        }
        if(right!=null){
            pr.put(right,root);
        }
        buildup(root.left,target,pr);
        buildup(root.right,target,pr);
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
}