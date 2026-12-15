class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        int n = pushed.length;

        Stack<Integer> st = new Stack<>();
        int idx = 0;

        for(int i=0; i<n; i++){
            st.push(pushed[i]);
            while(!st.isEmpty() && st.peek() == popped[idx]){
                st.pop();
                idx++;
            }

        }
        if(st.isEmpty()) return true;
        else return false;
    }
}