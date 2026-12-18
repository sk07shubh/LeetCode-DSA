class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;

        if(grid[0][0] == 1 || grid[n-1][n-1] == 1){
            return -1;
        }
        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{0,0});
        q.add(null);
        grid[0][0] = 1;

        int distance = 1;
        int[][] directions = {
            {-1,0},{1,0},{0,-1},{0,1},
            {-1,-1},{-1,1},{1,-1},{1,1}
        };

        while(!q.isEmpty()){
            int[] curr = q.poll();

            if(curr == null){
                if(q.isEmpty()){
                    break;
                }

                distance++;
                q.add(null);
            }else{
                int r = curr[0];
                int c = curr[1];
                if(r == n-1 && c == n-1){
                    return distance;
                }
                for(int[] d : directions){
                    int i = r+d[0];
                    int j = c+d[1];

                    if(i>=0 && j>=0 && i<n && j<n && grid[i][j] == 0){
                        q.add(new int[]{i,j});
                        grid[i][j] = 1;
                    }
                }
            }
        }

        return -1;
    }
}