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
    private int count(TreeNode root,int Count){
        if(root==null) return Integer.MAX_VALUE;

        Count++;

        if(root.left==null && root.right==null){
            return Count;
        }

        int left=count(root.left,Count);
        int right=count(root.right,Count);

        return Math.min(left,right);
    }

    public int minDepth(TreeNode root){
        if(root==null) return 0;
        return count(root,0);
    }
}