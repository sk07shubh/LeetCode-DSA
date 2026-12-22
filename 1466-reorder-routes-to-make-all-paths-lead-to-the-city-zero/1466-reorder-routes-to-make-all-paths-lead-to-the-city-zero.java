class Solution {
    public int minReorder(int n,int[][] connections) {
        List<List<int[]>> adj = new ArrayList<>();

        for(int i = 0;i < n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge : connections){
            int a = edge[0];
            int b = edge[1];
            adj.get(a).add(new int[]{b,1});
            adj.get(b).add(new int[]{a,0});
        }
        boolean[] visited = new boolean[n];
        return dfs(0,adj,visited);
    }

    public int dfs(int node,List<List<int[]>> adj,boolean[] visited){
        visited[node] = true;
        int count = 0;
        for(int[] edge : adj.get(node)){
            int neighbor = edge[0];
            int cost = edge[1];
            if(!visited[neighbor]){
                count += cost;
                count += dfs(neighbor,adj,visited);
            }
        }
        return count;
    }
}