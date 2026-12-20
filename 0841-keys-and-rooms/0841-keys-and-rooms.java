class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] visited = new boolean[n];

        dfs(rooms,visited,0);
        for(boolean v : visited){
            if(!v){
                return false;
            }
        }
        return true;
    }

    public void dfs(List<List<Integer>> rooms,boolean[] visited,int node){
        if(visited[node]){
            return;
        }
        visited[node] = true;

        for(int next : rooms.get(node)){
            dfs(rooms,visited,next);
        }
    }
}