class Solution {
    public long countPairs(int n,int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        boolean[] visited = new boolean[n];
        long ans = 0;
        int remaining = n;

        for(int i=0;i<n;i++){
            if(!visited[i]){
                int size = dfs(adj,visited,i);

                remaining -= size;
                ans += (long)size*remaining;
            }
        }
        return ans;
    }

    public int dfs(List<List<Integer>> adj,boolean[] visited,int node){
        if(visited[node]){
            return 0;
        }
        visited[node] = true;
        int size = 1;

        for(int next : adj.get(node)){
            size += dfs(adj,visited,next);
        }
        return size;
    }
}