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
    public boolean isCousins(TreeNode root,int x,int y){
        if(root == null) return false;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while(q.peek() != null){
            boolean foundX = false;
            boolean foundY = false;

            while(q.peek() != null){
                TreeNode node = q.poll();

                if(node.val == x) foundX = true;
                if(node.val == y) foundY = true;

                if(node.left != null && node.right != null){
                    if((node.left.val == x && node.right.val == y) ||
                       (node.left.val == y && node.right.val == x)){
                        return false;
                    }
                }

                if(node.left != null) q.add(node.left);
                if(node.right != null) q.add(node.right);
            }

            if(foundX && foundY) return true;
            if(foundX || foundY) return false;

            q.add(q.poll());
        }

        return false;
    }
}