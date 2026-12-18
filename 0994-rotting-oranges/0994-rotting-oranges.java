class Solution{
    public int orangesRotting(int[][] grid){
        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;
        int minutes = 0;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i,j});
                }else if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }
        q.add(null);
        int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};

        while(!q.isEmpty()){
            int[] curr = q.poll();
            if(curr == null){
                if(q.isEmpty()){
                    break;
                }
                minutes++;
                q.add(null);
            }else{
                for(int[] d : directions){
                    int i = curr[0]+d[0];
                    int j = curr[1]+d[1];
                    if(i>=0 && j>=0 && i<m && j<n && grid[i][j]==1){
                        grid[i][j] = 2;
                        fresh--;
                        q.add(new int[]{i,j});
                    }
                }
            }
        }
        return fresh == 0 ? minutes : -1;
    }
}