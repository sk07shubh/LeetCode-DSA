class Solution {
    public int largestIsland(int[][] grid) {
        int n = grid.length;
        Map<Integer, Integer> map = new HashMap<>();

        int id = 2;
        int max = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1){
                    int area = dfs(grid, i, j, id);
                    map.put(id, area);
                    max = Math.max(max, area);
                    id++;
                }
            }
        }
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 0){
                    Set<Integer> set = new HashSet<>();

                    int area = 1;
                    if(i > 0) set.add(grid[i-1][j]);
                    if(i < n-1) set.add(grid[i+1][j]);
                    if(j > 0) set.add(grid[i][j-1]);
                    if(j < n-1) set.add(grid[i][j+1]);
                    for(int x : set){
                        area += map.getOrDefault(x, 0);
                    }
                    max = Math.max(max, area);
                }
            }
        }
        return max == 0 ? n * n : max;
    }

    public int dfs(int[][] grid, int i, int j, int id){
        int n = grid.length;

        if(i < 0 || j < 0 || i >= n || j >= n || grid[i][j] != 1){
            return 0;
        }
        grid[i][j] = id;
        return 1+ dfs(grid, i+1, j, id)+ dfs(grid, i-1, j, id)+ dfs(grid, i, j+1, id)+ dfs(grid, i, j-1, id);
    }
}