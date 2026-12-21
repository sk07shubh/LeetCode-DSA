class Solution {
    public int maximumDetonation(int[][] bombs) {
        int n = bombs.length;
        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0;i < n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0;i < n;i++){
            for(int j = 0;j < n;j++){
                if(i == j){
                    continue;
                }
                long dx = bombs[i][0] - bombs[j][0];
                long dy = bombs[i][1] - bombs[j][1];
                long r = bombs[i][2];

                if(dx * dx + dy * dy <= r * r){
                    adj.get(i).add(j);
                }
            }
        }

        int ans = 0;
        for(int i = 0;i < n;i++){
            boolean[] visited = new boolean[n];
            ans = Math.max(ans,dfs(i,adj,visited));
        }
        return ans;
    }

    public int dfs(int node,List<List<Integer>> adj,boolean[] visited){
        visited[node] = true;
        int count = 1;

        for(int neighbor : adj.get(node)){
            if(!visited[neighbor]){
                count += dfs(neighbor,adj,visited);
            }
        }
        return count;
    }
}