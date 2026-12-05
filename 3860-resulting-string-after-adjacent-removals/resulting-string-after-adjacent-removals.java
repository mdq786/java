class Solution {
    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        int diff;
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(st.size()>0){
                diff = Math.abs(st.peek() - ch);
                if(diff == 1 || diff == 25) {
                    st.pop();
                    continue;
                }
            }
            st.push(ch);
        }
        StringBuilder ans = new StringBuilder();
        for(char c : st) {
            ans.append(c);
        }
        return ans.toString();
    }
}