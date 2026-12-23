
class Pair {
        String node;
        double val;

        Pair(String node, double val){
            this.node = node;
            this.val = val;
        }
    }
class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, List<Pair>> adj = new HashMap<>();

        for(int i = 0; i < equations.size(); i++){
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);
            adj.putIfAbsent(a, new ArrayList<>());
            adj.putIfAbsent(b, new ArrayList<>());

            adj.get(a).add(new Pair(b, values[i]));
            adj.get(b).add(new Pair(a, 1.0 / values[i]));
        }

        double[] ans = new double[queries.size()];
        for(int i = 0; i < queries.size(); i++){
            String a = queries.get(i).get(0);
            String b = queries.get(i).get(1);

            if(!adj.containsKey(a) || !adj.containsKey(b)){
                ans[i] = -1.0;
            }else if(a.equals(b)){
                ans[i] = 1.0;
            }else{
                Set<String> visited = new HashSet<>();
                ans[i] = dfs(a, b, adj, visited, 1.0);
            }
        }
        return ans;
    }

    public double dfs(String node, String target, Map<String, List<Pair>> adj, Set<String> visited, double product){
        if(node.equals(target)){
            return product;
        }
        visited.add(node);
        for(Pair p : adj.get(node)){
            if(!visited.contains(p.node)){
                double res = dfs(p.node, target, adj, visited, product * p.val);

                if(res != -1.0){
                    return res;
                }
            }
        }
        return -1.0;
    }

    
}