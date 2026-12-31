class Solution {
    public int countSpecialNumbers(int n) {
        String s = String.valueOf(n);
        int len = s.length();
        int ans = 0;

        for(int i = 1; i < len; i++){
            int count = 9;

            for(int j = 1; j < i; j++){
                count *= (10 - j);
            }

            ans += count;
        }
        boolean[] used = new boolean[10];

        for(int i =0;i < len;i++){
            int digit = s.charAt(i) - '0';

            for(int d = (i == 0 ? 1 : 0); d < digit; d++){
                if(!used[d]){
                    int ways = 1;
                    int remaining = len- i - 1;

                    for(int j = 0; j <remaining; j++){
                        ways *= (9 - i- j);
                    }
                    ans +=ways;
                }
            }
            if(used[digit]){
                return ans;
            }
            used[digit] = true;
        }
        return ans + 1;
    }
}