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
    private TreeNode create(int low , int high , int[] nums){
        if(low>high) return null;
        int mid = (low + high)/2;

        TreeNode root = new TreeNode(nums[mid]);
        root.left = create(low,mid-1,nums);
        root.right = create(mid+1,high,nums);

        return root;
    }
    public TreeNode sortedArrayToBST(int[] nums) {
        int n = nums.length;
        return create(0,n-1,nums);
    }
}