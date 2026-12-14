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
    int pre = 0;
    int in = 0;

    private TreeNode create(int[] preorder,int[] inorder,long bound){
        if(pre == preorder.length) return null;

        if(inorder[in] == bound){
            in++;
            return null;
        }

        TreeNode root = new TreeNode(preorder[pre]);
        pre++;

        root.left = create(preorder,inorder,root.val);
        root.right = create(preorder,inorder,bound);

        return root;
    }

    public TreeNode buildTree(int[] preorder,int[] inorder) {
        return create(preorder,inorder,Long.MAX_VALUE);
    }
}