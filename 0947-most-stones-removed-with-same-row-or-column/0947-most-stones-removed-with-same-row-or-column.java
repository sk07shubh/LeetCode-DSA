class Solution {
    public int removeStones(int[][] stones) {
        int n = stones.length;
        boolean[] visited = new boolean[n];
        int count = 0;

        for(int i=0;i<n;i++){
            if(!visited[i]){
                count++;
                dfs(stones,visited,i);
            }
        }
        return n-count;
    }

    public void dfs(int[][] stones,boolean[] visited,int node){
        if(visited[node]){
            return;
        }
        visited[node] = true;
        for(int i=0;i<stones.length;i++){
            if(stones[node][0] == stones[i][0] || stones[node][1] == stones[i][1]){
                dfs(stones,visited,i);
            }
        }
    }
}