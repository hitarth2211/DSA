class Solution {
    public long appealSum(String s) {
        long res = 0;
        int n =  s.length();
        int[] lastIdx = new int[26];
        Arrays.fill(lastIdx, -1);

        for(int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';
            int lastSeen = lastIdx[idx];

            // left * right(left is possible starting choices of substring and right is possible ending choices of substring)
            res += (long)(i - lastSeen) * (n - i);
            lastIdx[idx] = i;
        }
        return res;
    }
}