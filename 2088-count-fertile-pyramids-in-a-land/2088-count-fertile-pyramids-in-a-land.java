class Solution {
    private int countInvertedPyramids(int[][] original) {
        int rows = original.length;
        int cols = original[0].length;

        int[][] grid = new int[rows][];
        
        for (int i = 0; i < rows; i++) {
            grid[i] = original[i].clone();
        }

        int res = 0;
        for(int i = 1; i < rows; i++) {
            for(int j = 1; j < cols-1; j++) {
                if(grid[i][j] != 0 && grid[i-1][j] != 0) {
                    grid[i][j] = Math.min(grid[i-1][j-1], grid[i-1][j+1]) + 1;
                    res += grid[i][j] - 1;  
                }    
            }
        }
        return res;
    }
    public int countPyramids(int[][] grid) {
        int res = countInvertedPyramids(grid);

        int rows = grid.length;
        int[][] reverse = new int[rows][];
        for(int i = 0; i < rows; i++) {
            reverse[i] = grid[rows-i-1];
        }

        res += countInvertedPyramids(reverse);

        return res;
    }
}