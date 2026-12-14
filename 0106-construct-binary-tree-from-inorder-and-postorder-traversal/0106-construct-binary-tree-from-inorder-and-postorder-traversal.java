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
    int post;
    int in;

    private TreeNode create(int[] postorder,int[] inorder,long bound){
        if(post < 0) return null;

        if(inorder[in] == bound){
            in--;
            return null;
        }

        TreeNode root = new TreeNode(postorder[post]);
        post--;

        root.right = create(postorder,inorder,root.val);
        root.left = create(postorder,inorder,bound);

        return root;
    }

    public TreeNode buildTree(int[] inorder,int[] postorder) {
        post = postorder.length-1;
        in = inorder.length-1;

        return create(postorder,inorder,Long.MAX_VALUE);
    }
}