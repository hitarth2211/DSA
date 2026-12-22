class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int n = s.length();
        int uniq = 0;

        for(int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';
            freq[idx]++;
            if(freq[idx] == 1) uniq++;
        }
        if(uniq == k) return 0;
        Arrays.sort(freq);
        int remove = uniq - k;

        int res = 0;
        for(int i = 0; i < 26 && remove > 0; i++) {
            if(freq[i] > 0) {
                res += freq[i];
                remove--;
            }
        }

        return res;
    }
}