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
    int ans = Integer.MAX_VALUE;
    TreeNode prev = null;

    private void dfs(TreeNode root){
        if(root == null) return;

        dfs(root.left);

        if(prev != null){
            ans = Math.min(ans,root.val-prev.val);
        }

        prev = root;

        dfs(root.right);
    }

    public int getMinimumDifference(TreeNode root){
        dfs(root);
        return ans;
    }
}