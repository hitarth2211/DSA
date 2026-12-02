class Solution {
    long mod = 1_000_000_007;
    private long exp(int x, int n) {
        if(n <= 0) return 1;

        long p = exp(x, n >> 1);
        long res = p * p % mod;  
        if((n & 1) == 1) {
            res = (res * x) % mod;
        } 
        return res;
    }
    public int countValidStrings(int n, int k) {
        return (int)(exp(26, k) * exp(25, n-k) % mod);
    }
}