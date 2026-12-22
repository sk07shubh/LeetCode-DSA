class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] state = new int[n];

        List<Integer> ans = new ArrayList<>();
        for(int i = 0;i < n;i++){
            if(dfs(i,graph,state)){
                ans.add(i);
            }
        }
        return ans;
    }

    public boolean dfs(int node,int[][] graph,int[] state){
        if(state[node] == 1 || state[node] == 3){
            return false;
        }
        if(state[node] == 2){
            return true;
        }
        state[node] = 1;
        for(int neighbor : graph[node]){
            if(!dfs(neighbor,graph,state)){
                state[node] = 3;
                return false;
            }
        }
        state[node] = 2;
        return true;
    }
}