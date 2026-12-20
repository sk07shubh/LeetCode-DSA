class Solution {
    public int shortestBridge(int[][] grid) {
        int n = grid.length;
        Queue<int[]> q = new LinkedList<>();
        boolean found = false;

        for(int i=0;i<n && !found;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j] == 1){
                    dfs(grid,i,j,q);
                    found = true;
                    break;
                }
            }
        }
        int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};

        while(!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            int distance = curr[2];

            for(int[] d : directions){
                int i = r+d[0];
                int j = c+d[1];
                if(i>=0 && j>=0 && i<n && j<n){
                    if(grid[i][j] == 1){
                        return distance;
                    }
                    if(grid[i][j] == 0){
                        grid[i][j] = 2;
                        q.add(new int[]{i,j,distance+1});
                    }
                }
            }
        }
        return -1;
    }

    public void dfs(int[][] grid,int i,int j,Queue<int[]> q){
        if(i<0 || j<0 || i>=grid.length || j>=grid.length || grid[i][j]!=1){
            return;
        }
        grid[i][j] = 2;
        q.add(new int[]{i,j,0});

        dfs(grid,i-1,j,q);
        dfs(grid,i+1,j,q);
        dfs(grid,i,j-1,q);
        dfs(grid,i,j+1,q);
    }
}