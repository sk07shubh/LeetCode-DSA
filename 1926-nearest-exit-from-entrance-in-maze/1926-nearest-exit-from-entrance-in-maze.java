class Solution {
    public int nearestExit(char[][] maze,int[] entrance) {
        int m = maze.length;
        int n = maze[0].length;

        Queue<int[]> q = new LinkedList<>();

        q.add(entrance);
        q.add(null);
        maze[entrance[0]][entrance[1]] = '+';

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
                int r = curr[0];
                int c = curr[1];

                if(distance>0 && (r==0 || c==0 || r==m-1 || c==n-1)){
                    return distance;
                }
                for(int[] d : directions){
                    int i = r+d[0];
                    int j = c+d[1];
                    if(i>=0 && j>=0 && i<m && j<n && maze[i][j]=='.'){
                        q.add(new int[]{i,j});
                        maze[i][j] = '+';
                    }
                }
            }
        }

        return -1;
    }
}