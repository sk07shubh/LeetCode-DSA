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
class Solution{
    private void inorder(TreeNode root,List<TreeNode> list){
        if(root == null) return;

        inorder(root.left,list);
        list.add(root);
        inorder(root.right,list);
    }

    public TreeNode increasingBST(TreeNode root){
        if(root == null) return null;

        List<TreeNode> list = new ArrayList<>();
        inorder(root,list);
        int n = list.size();
        for(int i=0;i<n-1;i++){
            list.get(i).left = null;
            list.get(i).right = list.get(i+1);
        }

        TreeNode last = list.get(n-1);
        last.left = null;
        last.right = null;

        return list.get(0);
    }
}