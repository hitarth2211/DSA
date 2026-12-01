class Solution {
    long ab, bc, ac, abc;
    private long gcd(long x, long y) {
        while(y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }
    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
    private long countUglyNumber(long n, long a, long b, long c) {
        long count = n/a + n/b + n/c;
        
        count -= n/ab;
        count -= n/bc;
        count -= n/ac;

        count += n/abc;
        
        return count;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
 
        // brute force
        // int count = 0, res = 0;
        // for(int i = 1; ; i++) {
        //     if(i % a == 0) count++;
        //     else if(i % b == 0) count++;
        //     else if(i % c == 0) count++;
        //     if(count == n) {
        //         res = i;
        //         break;
        //     }
        // }
        // return res;

        ab = lcm(a, b);
        bc = lcm(b, c);
        ac = lcm(a, c);
        abc = lcm(ab, c);
        
        long l = 1, r = 2000000000;

        while(l < r) {
            long mid = l + (r - l) / 2;
            if(countUglyNumber(mid, a, b, c) >= n) {  
                r = mid;
            }
            else l = mid + 1;
        }
        return (int)l;
    }
}