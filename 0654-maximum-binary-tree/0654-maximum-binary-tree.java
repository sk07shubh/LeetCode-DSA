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
    private TreeNode create(int low,int high,int[] nums){
        if(low > high) return null;

        int maxIndex = low;

        for(int i = low+1;i <= high;i++){
            if(nums[i] > nums[maxIndex]){
                maxIndex = i;
            }
        }

        TreeNode root = new TreeNode(nums[maxIndex]);

        root.left = create(low,maxIndex-1,nums);
        root.right = create(maxIndex+1,high,nums);

        return root;
    }

    public TreeNode constructMaximumBinaryTree(int[] nums) {
        return create(0,nums.length-1,nums);
    }
}