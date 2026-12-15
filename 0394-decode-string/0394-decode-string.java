class Solution {
    public String decodeString(String s) {
        Stack<Integer> countStack = new Stack<>();
        Stack<String> stringStack = new Stack<>();

        String curr = "";
        int num = 0;

        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                num = num * 10 + (ch-'0');
            }else if(ch == '['){
                countStack.push(num);
                stringStack.push(curr);

                num = 0;
                curr = "";
            }else if(ch == ']'){
                int count = countStack.pop();
                String prev = stringStack.pop();

                curr = prev + curr.repeat(count);
            }else{
                curr += ch;
            }
        }

        return curr;
    }
}