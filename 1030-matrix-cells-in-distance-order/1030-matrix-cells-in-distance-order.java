class Solution {
    public int[][] allCellsDistOrder(int rows,int cols,int rCenter,int cCenter) {
        int[][] ans = new int[rows*cols][2];
        boolean[][] visited = new boolean[rows][cols];

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{rCenter,cCenter});
        visited[rCenter][cCenter] = true;

        int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};
        int index = 0;

        while(!q.isEmpty()){
            int[] curr = q.poll();

            ans[index++] = curr;

            for(int[] d : directions){
                int i = curr[0]+d[0];
                int j = curr[1]+d[1];

                if(i>=0 && j>=0 && i<rows && j<cols && !visited[i][j]){
                    q.add(new int[]{i,j});
                    visited[i][j] = true;
                }
            }
        }
        return ans;
    }
}