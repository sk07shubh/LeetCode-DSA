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
    int post = 0;

    private TreeNode create(int[] preorder,int[] postorder){
        TreeNode root = new TreeNode(preorder[pre]);
        pre++;

        if(root.val != postorder[post]){
            root.left = create(preorder,postorder);
        }

        if(root.val != postorder[post]){
            root.right = create(preorder,postorder);
        }

        post++;

        return root;
    }

    public TreeNode constructFromPrePost(int[] preorder,int[] postorder) {
        return create(preorder,postorder);
    }
}