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
    public TreeNode deleteNode(TreeNode root, int key) {
        return search(root,key);
    }
    public TreeNode search(TreeNode root,int key){
        if(root==null){
            return null;
        }
        if(root.val==key){
            //find its right min
            TreeNode min=rightmin(root.right);
            //if no min, obviously complete delete the node..so the parent should point ot null..so retrn null
            if(min==null){
                return root.left;
            }
            root.val=min.val;
            root.right=fix(root.right,min);
            return root;
        }
        if(key<root.val){
            root.left=search(root.left,key);
            return root;
        }
        root.right=search(root.right,key);
        return root;
    }
    public TreeNode fix(TreeNode root,TreeNode min){
        if(root==null){
            return null;
        }
        if(root==min){
            return min.right;
        }
        if(min.val<root.val){
            root.left=fix(root.left,min);
            return root;
        }
        root.right=fix(root.right,min);
        return root;
    }
    public TreeNode rightmin(TreeNode root){
        if(root==null){
            return null;
        }
        if(root.left==null){
            return root;
        }
        return rightmin(root.left);
    }
}