class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
        int n = s.length();
        for(int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if(st.length() > 0) {
                int d = Math.abs(st.charAt(st.length()-1) - c); 
                if(d == 1 || d == 25) {
                    st.deleteCharAt(st.length()-1);
                    continue;
                }
            } 
            st.append(c);
        }
        return st.toString();
    }
}