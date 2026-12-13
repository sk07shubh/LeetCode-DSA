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
    int idx = 0;
    HashMap<Integer,Integer> map = new HashMap<>();

    private TreeNode create(int low,int high,int[] preorder){
        if(low > high) return null;

        TreeNode root = new TreeNode(preorder[idx]);
        idx++;

        int mid = map.get(root.val);

        root.left = create(low, mid-1, preorder);
        root.right = create(mid+1, high, preorder);

        return root;
    }

    public TreeNode buildTree(int[] preorder,int[] inorder){
        int n = inorder.length;
        for(int i = 0;i < n;i++){
            map.put(inorder[i],i);
        }

        return create(0,n-1,preorder);
    }
}