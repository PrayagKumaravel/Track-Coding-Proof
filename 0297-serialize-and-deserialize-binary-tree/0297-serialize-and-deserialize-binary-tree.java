/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
    int i=0;
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        //just preorder string
        return dfs(root,new StringBuilder()).toString();
    }
    public StringBuilder dfs(TreeNode root,StringBuilder temp){
        if(root==null){
            temp.append("N ");
            return temp;
        }
        temp.append(root.val+" ");
        temp=dfs(root.left,temp);
        temp=dfs(root.right,temp);
        return temp;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] nodes=data.split("\\s+");
        i=0;
        return buildup(nodes);
    }
    public TreeNode buildup(String[] nodes){
        if(i>=nodes.length){
            return null;
        }
        if(nodes[i].equals("N")){
            return null;
        }
        TreeNode root=new TreeNode(Integer.parseInt(nodes[i]));
        i++;
        root.left=buildup(nodes);
        i++;
        root.right=buildup(nodes);
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));