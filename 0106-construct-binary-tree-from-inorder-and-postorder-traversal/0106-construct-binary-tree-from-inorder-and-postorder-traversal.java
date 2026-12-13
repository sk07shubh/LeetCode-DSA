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
    int idx;
    HashMap<Integer,Integer> map = new HashMap<>();

    private TreeNode create(int low,int high,int[] postorder){
        if(low > high) return null;

        TreeNode root = new TreeNode(postorder[idx]);
        idx--;

        int mid = map.get(root.val);

        root.right = create(mid+1,high,postorder);
        root.left = create(low,mid-1,postorder);

        return root;
    }

    public TreeNode buildTree(int[] inorder,int[] postorder) {
        int n = inorder.length;
        idx = n-1;

        for(int i = 0;i<n;i++){
            map.put(inorder[i],i);
        }

        return create(0,n-1,postorder);
    }
}