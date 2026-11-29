class Solution {
    private boolean[] bfs(int src, List<List<Integer>> adj, int n) {
        boolean[] vis = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        
        q.offer(src);
        vis[src] = true;
        while(!q.isEmpty()) {
            int node = q.poll();
            for(int neigh : adj.get(node)) {
                if(!vis[neigh]) {
                    vis[neigh] = true;
                    q.offer(neigh);
                }
            }
        }

        return vis;
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int m = requests.length;
        int len = restrictions.length;
        boolean[] res = new boolean[m];

        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n ; i++) adj.add(new ArrayList<>());
        for(int i = 0; i < m; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            boolean[] visU = bfs(u, adj, n);
            boolean[] visV = bfs(v, adj, n);
            boolean valid = true;
            
            for(int[] r: restrictions) {
                int a = r[0];
                int b = r[1];
                if((visU[a] && visV[b]) || (visU[b] && visV[a])) {
                    valid = false;
                    break;
                }
            }
            if(valid) {
                res[i] = true;
                adj.get(u).add(v);
                adj.get(v).add(u);
            }
        }

        return res;
    }
}