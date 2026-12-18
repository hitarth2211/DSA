class Solution {
    // recursion and memo(l & i chaining so n^2 + one for loop inside solve so total ~ n^3)also gives TLE
    int[] prefixSum;
    int[] costPrefixSum;
    int K, n;

    // brute force
    // private long solve(int l, int i) {
    //     if(l == n) return 0;
    //     long best = Long.MAX_VALUE;
    //     for(int r = l; r < n; r++) {
    //         int subCost = costPrefixSum[r] - ((l > 0) ? costPrefixSum[l-1] : 0);
    //         long currCost = (prefixSum[r] + K * i) * subCost;

    //         best = Math.min(best, currCost + solve(r+1, i+1));  
    //     }
    //     return best;
    // }

    
    // memo using only one parameter l
    long[] memo;
    private long solve(int l) {
        if(l == n) return 0;
        
        if(memo[l] != -1) return memo[l];

        long best = Long.MAX_VALUE;

        long costBeforeStart = (l > 0) ? costPrefixSum[l-1] : 0;
        long remainingCostSum = costPrefixSum[n-1] - costBeforeStart;// [l,n-1] ka cost sum;
        
        for(int r = l; r < n; r++) {
            long subarrayCostSum = costPrefixSum[r] - costBeforeStart;

            // X + Y 
            long currSubarrayCost = (prefixSum[r] * subarrayCostSum) + (K * remainingCostSum);

            best = Math.min(best, currSubarrayCost + solve(r+1));  
        }

        return memo[l] = best;
    }
    public long minimumCost(int[] nums, int[] cost, int k) {
        K = k;
        n = nums.length;
        prefixSum = new int[n];
        costPrefixSum = new int[n];
        memo = new long[1001];
        Arrays.fill(memo, -1);

        prefixSum[0] = nums[0];
        costPrefixSum[0] = cost[0];

        for(int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i-1] + nums[i];
            costPrefixSum[i] = costPrefixSum[i-1] + cost[i];
        }

        return solve(0);
    }
}