class Solution {
    public String removeKdigits(String num,int k) {
        Stack<Character> st = new Stack<>();

        for(char ch : num.toCharArray()){
            while(!st.isEmpty() && st.peek() > ch && k > 0){
                st.pop();
                k--;
            }
            st.push(ch);
        }

        while(k > 0){
            st.pop();
            k--;
        }

        StringBuilder ans = new StringBuilder();

        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        ans.reverse();

        while(ans.length() > 0 && ans.charAt(0) == '0'){
            ans.deleteCharAt(0);
        }

        return ans.length() == 0 ? "0" : ans.toString();
    }
}