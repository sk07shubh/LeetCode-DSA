class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        int S = s.length();
        int T = t.length();

        int a = 0;
        int b = 0;
        int cost = 0;
        int maxLen = 0;

        while(b<S){
            int absDiff = Math.abs(s.charAt(b) - t.charAt(b));
            cost += absDiff;
            while(cost > maxCost){
                cost -= Math.abs(s.charAt(a) - t.charAt(a));
                a++;
            }
            maxLen = Math.max(maxLen,b-a+1);
            b++;

        }
        return maxLen;
    }
}