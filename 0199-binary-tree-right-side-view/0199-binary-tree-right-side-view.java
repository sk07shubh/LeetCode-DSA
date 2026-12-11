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
    public List<Integer> rightSideView(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;

        q.add(root);
        q.add(null);

        while (q.peek() != null) {

            while(q.peek() != null){
                TreeNode node = q.poll();
                if(q.peek()==null){
                    result.add(node.val);
                }
                if(node.left != null) q. add(node.left);
                if (node.right != null) q.add(node.right);
            }
            q.add(q.poll());
        }

        return result;
    }
    
}