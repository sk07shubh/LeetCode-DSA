class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int m = isWater.length;
        int n = isWater[0].length;
        Queue<int[]> q = new LinkedList<>();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(isWater[i][j] == 1){
                    isWater[i][j] = 0;
                    q.add(new int[]{i,j});
                }else{
                    isWater[i][j] = -1;
                }
            }
        }

        int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};

        while(!q.isEmpty()){
            int[] curr = q.poll();

            for(int[] d : directions){
                int i = curr[0]+d[0];
                int j = curr[1]+d[1];
                if(i>=0 && j>=0 && i<m && j<n && isWater[i][j] == -1){
                    isWater[i][j] = isWater[curr[0]][curr[1]]+1;
                    q.add(new int[]{i,j});
                }
            }
        }
        return isWater;
    }
}