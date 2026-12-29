class Solution {
    int[] memo;
    private int solve(int mask, int[] indegree, int n, int[] score, List<List<Integer>> adj) {
        if(mask == ((1 << n) - 1)) return 0;
        
        if(memo[mask] != -1) return memo[mask];

        int pos = Integer.bitCount(mask) + 1;
        int maxScore = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++) {
            if((mask & (1<<i)) != 0) continue;
            if(indegree[i] != 0) continue;

            for(int child : adj.get(i)) 
                indegree[child]--;

            maxScore = Math.max(maxScore, 
                       score[i]*pos + solve(mask | (1<<i), indegree, n, score, adj));

            for(int child : adj.get(i)) 
                indegree[child]++;
        }

        return memo[mask] = maxScore;
    }
    
    public int maxProfit(int n, int[][] edges, int[] score) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[n];
        memo = new int[1 << n];

        Arrays.fill(memo, -1);

        for(int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for(int[] edge: edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            indegree[v]++;
        }

        return solve(0, indegree, n, score, adj);
    }
}