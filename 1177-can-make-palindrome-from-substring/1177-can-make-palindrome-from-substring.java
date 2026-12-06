class Solution{
    public List<Boolean> canMakePaliQueries(String s,int[][] queries){
        int n = s.length();
        int[][] prefix = new int[n+1][26];

        for(int i=0;i<n;i++){
            for(int j=0;j<26;j++){
                prefix[i+1][j] = prefix[i][j];
            }
            prefix[i+1][s.charAt(i) - 'a']++;
        }

        List<Boolean> ans=new ArrayList<>();

        for(int[] q:queries){
            int l = q[0], r = q[1],k = q[2];
            int odd = 0;

            for(int i=0;i<26;i++){
                int freq = prefix[r+1][i] - prefix[l][i];

                if(freq%2 != 0){
                    odd++;
                }
            }

            ans.add(odd/2 <= k);
        }

        return ans;
    }
}