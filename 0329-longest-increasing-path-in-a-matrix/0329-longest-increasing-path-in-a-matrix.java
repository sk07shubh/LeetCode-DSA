class Solution {
    int[][] dp;
    int m, n;

    int[][] dirs = {
        {0, 1},
        {0, -1},
        {1, 0},
        {-1, 0}
    };
    public int longestIncreasingPath(int[][] matrix) {
        m = matrix.length;
        n = matrix[0].length;

        dp = new int[m][n];

        int ans = 0;

        for(int i = 0;i < m; i++){
            for(int j = 0; j< n; j++){
                ans = Math.max(ans, dfs(matrix, i, j));
            }
        }
        return ans;
    }
    public int dfs(int[][] matrix, int i, int j) {
        if(dp[i][j] != 0){
            return dp[i][j];
        }
        dp[i][j] = 1;

        for(int[] dir : dirs){
            int ni = i + dir[0];
            int nj = j + dir[1];

            if(ni >= 0 && nj >=0 && ni < m && nj < n &&
               matrix[ni][nj] >matrix[i][j]){

                dp[i][j] = Math.max(
                    dp[i][j],
                    1 + dfs(matrix, ni, nj)
                );
            }
        }
        return dp[i][j];
    }
}