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
    private void dfs(TreeNode root,List<TreeNode> list){
        if(root == null) return;

        dfs(root.left,list);
        list.add(root);
        dfs(root.right,list);
    }

    private TreeNode create(int low,int high,List<TreeNode> list){
        if(low > high) return null;

        int mid = (low+high)/2;
        TreeNode root = list.get(mid);

        root.left = create(low,mid-1,list);
        root.right = create(mid+1,high,list);

        return root;
    }

    public TreeNode balanceBST(TreeNode root){
        List<TreeNode> list = new ArrayList<>();
        dfs(root,list);

        return create(0,list.size()-1,list);
    }
}