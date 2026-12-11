/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution{
    public Node connect(Node root){
        if(root == null) return null;

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while(q.peek() != null){
            while(q.peek() != null){
                Node node = q.poll();

                node.next = q.peek();

                if(node.left != null) q.add(node.left);
                if(node.right != null) q.add(node.right);
            }

            q.add(q.poll());
        }

        return root;
    }
}