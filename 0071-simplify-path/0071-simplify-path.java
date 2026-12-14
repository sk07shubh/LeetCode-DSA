class Solution{
    public String simplifyPath(String path){
        Stack<String> st=new Stack<>();

        for(String s:path.split("/")){
            if(s.equals("") || s.equals(".")){
                continue;
            }else if(s.equals("..")){
                if(!st.isEmpty()){
                    st.pop();
                }
            }else{
                st.push(s);
            }
        }

        StringBuilder ans=new StringBuilder();

        for(String s:st){
            ans.append("/").append(s);
        }

        return ans.length() == 0 ? "/" : ans.toString();
    }
}