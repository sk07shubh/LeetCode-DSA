class Solution {
    public List<List<Integer>> getAncestors(int n,int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0;i < n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            adj.get(edge[0]).add(edge[1]);
        }
        List<TreeSet<Integer>> temp = new ArrayList<>();
        for(int i = 0;i < n;i++){
            temp.add(new TreeSet<>());
        }
        for(int i = 0;i < n;i++){
            boolean[] visited = new boolean[n];
            dfs(i,i,adj,visited,temp);
        }
        List<List<Integer>> ans = new ArrayList<>();
        for(TreeSet<Integer> set : temp){
            ans.add(new ArrayList<>(set));
        }
        return ans;
    }

    public void dfs(int start,int node,List<List<Integer>> adj,boolean[] visited,List<TreeSet<Integer>> ans){

        visited[node] = true;

        for(int neighbor : adj.get(node)){
            if(!visited[neighbor]){
                ans.get(neighbor).add(start);
                dfs(start,neighbor,adj,visited,ans);
            }
        }
    }
}