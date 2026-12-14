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
    int index = 0;
    HashMap<Integer,Integer> map = new HashMap<>();

    private TreeNode create(int low,int high,int[] preorder){
        if(low > high) return null;

        TreeNode root = new TreeNode(preorder[index]);
        index++;

        if(low == high) return root;

        int mid = map.get(preorder[index]);

        root.left = create(low,mid,preorder);
        root.right = create(mid+1,high-1,preorder);

        return root;
    }

    public TreeNode constructFromPrePost(int[] preorder,int[] postorder){
        for(int i = 0;i < postorder.length;i++){
            map.put(postorder[i],i);
        }

        return create(0,postorder.length-1,preorder);
    }
}