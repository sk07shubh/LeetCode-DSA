class Solution {
    public int[] gardenNoAdj(int n,int[][] paths) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0;i <= n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] path : paths){
            adj.get(path[0]).add(path[1]);
            adj.get(path[1]).add(path[0]);
        }
        int[] ans = new int[n + 1];

        for(int i = 1;i <= n;i++){
            boolean[] used = new boolean[5];
            for(int neighbor : adj.get(i)){
                used[ans[neighbor]] = true;
            }
            for(int color = 1;color <= 4;color++){
                if(!used[color]){
                    ans[i] = color;
                    break;
                }
            }
        }
        return Arrays.copyOfRange(ans,1,n + 1);
    }
}