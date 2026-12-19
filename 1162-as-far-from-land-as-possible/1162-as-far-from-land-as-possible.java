class Solution {
    public int maxDistance(int[][] grid) {
        int n = grid.length;
        Queue<int[]> q = new LinkedList<>();

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j] == 1){
                    q.add(new int[]{i,j});
                }
            }
        }
        if(q.isEmpty() || q.size() == n*n){
            return -1;
        }
        q.add(null);
        int distance = 0;

        int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};
        while(!q.isEmpty()){
            int[] curr = q.poll();
            if(curr == null){
                if(q.isEmpty()){
                    break;
                }
                distance++;
                q.add(null);
            }else{
                for(int[] d : directions){
                    int i = curr[0]+d[0];
                    int j = curr[1]+d[1];
                    if(i>=0 && j>=0 && i<n && j<n && grid[i][j]==0){
                        grid[i][j] = 1;
                        q.add(new int[]{i,j});
                    }
                }
            }
        }
        return distance;
    }
}