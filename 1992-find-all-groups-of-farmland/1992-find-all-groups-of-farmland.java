class Solution {
    int m, n;
    int[][] dirs = {{-1,0}, {0,1}, {0,-1}, {1,0}};

    private void dfs(int i, int j, int[] r2, int[] c2, int[][] land, boolean[][] vis) {
        vis[i][j] = true;

        r2[0] = Math.max(r2[0], i);
        c2[0] = Math.max(c2[0], j);

        for(int[] dir: dirs) {
            int ni = i + dir[0];
            int nj = j + dir[1];

            if(ni >= 0 && ni < m && nj >= 0 && nj < n && land[ni][nj] == 1 && !vis[ni][nj]) {
                dfs(ni, nj, r2, c2, land, vis);
            }
        }    
    }
    public int[][] findFarmland(int[][] land) {
        m = land.length; n = land[0].length;
        boolean[][] vis = new boolean[m][n];
        List<int[]> res = new ArrayList<>();

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(!vis[i][j] && land[i][j] == 1) {
                    int r1 = i;
                    int c1 = j;
                    int[] r2 = {-1};
                    int[] c2 = {-1};
                    dfs(i, j, r2, c2, land, vis);
                    res.add(new int[]{r1, c1, r2[0], c2[0]});
                }
            } 
        }
        
        return res.toArray(new int[res.size()][4]);
    }
}