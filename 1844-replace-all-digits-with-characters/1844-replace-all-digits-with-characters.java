class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++) {
            if(i % 2 == 0) sb.append(s.charAt(i));
            else {
                int ch = s.charAt(i-1) - 'a';
                char pos = (char)((s.charAt(i) - '0' + ch) + 'a');
                sb.append(pos);
            } 
        }
        return sb.toString();
    }
}