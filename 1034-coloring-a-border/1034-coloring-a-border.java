class Solution {
    public int[][] colorBorder(int[][] grid,int row,int col,int color) {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];
        List<int[]> border = new ArrayList<>();

        int original = grid[row][col];

        dfs(grid,row,col,original,visited,border);
        for(int[] cell : border){
            grid[cell[0]][cell[1]] = color;
        }
        return grid;
    }

    public void dfs(int[][] grid,int i,int j,int original,boolean[][] visited,List<int[]> border){

        visited[i][j] = true;
        boolean isBorder = false;

        int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};

        for(int[] d : directions){
            int r = i+d[0];
            int c = j+d[1];

            if(r<0 || c<0 || r>=grid.length || c>=grid[0].length || grid[r][c] != original){
                isBorder = true;
            }else if(!visited[r][c]){
                dfs(grid,r,c,original,visited,border);
            }
        }

        if(isBorder){
            border.add(new int[]{i,j});
        }
    }
}