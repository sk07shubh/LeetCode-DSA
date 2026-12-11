class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;

        q.add(root);
        q.add(null);

        while (q.peek() != null) {
            
            List<Integer> level = new ArrayList<>();

            while(q.peek() != null){
                TreeNode node = q.poll();
                level.add(node.val);

                if (node.left != null) q.offer(node.left);
                if (node.right != null) q.offer(node.right);
            }
            q.add(q.poll());

            result.add(level);
        }

        return result;
    }
}