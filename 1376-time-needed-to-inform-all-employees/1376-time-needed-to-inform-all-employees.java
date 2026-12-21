class Solution {
    public int numOfMinutes(int n,int headID,int[] manager,int[] informTime) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0;i < n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0;i < n;i++){
            if(manager[i] != -1){
                adj.get(manager[i]).add(i);
            }
        }
        return dfs(headID,adj,informTime);
    }

    public int dfs(int node,List<List<Integer>> adj,int[] informTime){
        int max = 0;
        for(int child : adj.get(node)){
            max = Math.max(max,dfs(child,adj,informTime));
        }
        return informTime[node] + max;
    }
}