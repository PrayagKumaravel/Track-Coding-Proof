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
    int max=0;
    public int amountOfTime(TreeNode root, int start) {
        //lonhest path from start to leaf nodes
        HashMap<TreeNode,TreeNode> pr=new HashMap<>();
        TreeNode target=finder(root,start);
        dfs(target,0);
        buildup(root,target,pr);
        TreeNode child=target;
        int dis=0;
        while(child!=root){
            TreeNode parent=pr.get(child);
            dis++;
            max=Math.max(max,dis);
            if(parent.left==child){
                dfs(parent.right,dis+1);
            }
            else{
                dfs(parent.left,dis+1);
            }
            child=parent;
        }
        return max;
    }
    public void buildup(TreeNode root,TreeNode start,HashMap<TreeNode,TreeNode> pr){
        if(root==null){
            return;
        }
        if(root==start){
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
        buildup(root.left,start,pr);
        buildup(root.right,start,pr);
    }
    public void dfs(TreeNode root,int dis){
        if(root==null){
            return;//no need to check
        }
        max=Math.max(max,dis); //max is tracked on entering teh call 
        //because on entering a node i have the dis value from start
        dfs(root.left,dis+1);
        dfs(root.right,dis+1);
    }
    public TreeNode finder(TreeNode root,int start){
        if(root==null){
            return null;
        }
        if(root.val==start){
            return root;
        }
        TreeNode left=finder(root.left,start);
        TreeNode right=finder(root.right,start);
        if(left!=null){
            return left;
        }
        if(right!=null){
            return right;
        }
        return null;
    }
}