class Solution {
    public int[] smallestSufficientTeam(String[] req_skills, List<List<String>> people) {
        int n = req_skills.length;
        int m = people.size();

        HashMap<String, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            map.put(req_skills[i], i);
        }
        int[] skills =new int[m];

        for(int i = 0; i < m; i++){
            for(String s : people.get(i)){
                skills[i] |= (1 << map.get(s));
            }
        }
        int total = 1 << n;
        int[] dp = new int[total];
        Arrays.fill(dp,Integer.MAX_VALUE);

        dp[0] = 0;
        List<Integer>[] team = new ArrayList[total];

        for(int mask = 0; mask < total; mask++){
            if(dp[mask] == Integer.MAX_VALUE){
                continue;
            }
            for(int i = 0; i < m; i++){
                int next = mask | skills[i];

                if(next != mask && dp[next] > dp[mask] + 1){
                    dp[next] = dp[mask] +1;

                    team[next] = new ArrayList<>();
                    if(team[mask] != null){
                        team[next].addAll(team[mask]);
                    }
                    team[next].add(i);
                }
            }
        }
        return team[total -1].stream().mapToInt(Integer::intValue).toArray();
    }
}