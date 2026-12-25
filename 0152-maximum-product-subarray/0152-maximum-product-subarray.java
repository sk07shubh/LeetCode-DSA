class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;

        int[] maxDP = new int[n];
        int[] minDP = new int[n];

        maxDP[0] = nums[0];
        minDP[0] = nums[0];

        int ans = nums[0];

        for(int i = 1; i < n; i++){
            int a = nums[i] * maxDP[i-1];
            int b = nums[i] * minDP[i-1];

            maxDP[i] = Math.max(nums[i],Math.max(a,b));
            minDP[i] = Math.min(nums[i],Math.min(a,b));
            ans = Math.max(ans,maxDP[i]);
        }
        return ans;
    }
}