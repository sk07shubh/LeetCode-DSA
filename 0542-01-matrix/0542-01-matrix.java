class Solution{
    public int[][] updateMatrix(int[][] mat){
        int m = mat.length;
        int n = mat[0].length;
        Queue<int[]> q = new LinkedList<>();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j] == 0){
                    q.add(new int[]{i,j});
                }else{
                    mat[i][j] = -1;
                }
            }
        }
        int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}};
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];

            for(int[] d : directions){
                int i = r+d[0];
                int j = c+d[1];
                if(i>=0 && j>=0 && i<m && j<n && mat[i][j]==-1){
                    mat[i][j] = mat[r][c]+1;
                    q.add(new int[]{i,j});
                }
            }
        }
        return mat;
    }
}