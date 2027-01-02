class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int firstMax = Integer.MIN_VALUE, secondMax = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++) {
            int x = s.charAt(i) - '0';
            if(x >= 0 && x <= 9) {
                if(x > firstMax) {
                    secondMax = firstMax;
                    firstMax = x;
                }
                else if(x > secondMax && x != firstMax){
                    secondMax = x;
                }
            }
        }
        return secondMax == Integer.MIN_VALUE ? -1 : secondMax;
    }
}