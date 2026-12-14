class Solution {
    public int countPyramids(int[][] grid) {
        int count = 0;
        int[][] dp = new int[grid.length][grid[0].length];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        for(int i = 0 ; i < grid.length ; i++){
            for(int j = 0 ; j < grid[0].length ; j++){
                if(grid[i][j] == 1){
                    count += solve(i,j,grid , dp) - 1;
                }
            }
        }
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        for(int i = grid.length - 1 ; i >= 0 ; i--){
            for(int j = grid[0].length - 1 ; j >= 0 ; j--){
                if(grid[i][j] == 1){
                    count += solve2(i , j , grid ,dp) - 1;
                }
            }
        }
        return count;
    }
    // downward
    public int solve(int i , int j , int[][] grid ,int[][] dp){
        if(i >= grid.length || j >= grid[0].length || i < 0 || j<0) return 0;
        if(grid[i][j] == 0) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        int left = solve(i+1 , j-1 , grid , dp);
        int mid = solve(i+1 , j , grid , dp);
        int right = solve(i+1 , j+1 , grid , dp);

        return dp[i][j] = 1 + Math.min(left , Math.min(mid , right));
    }
    // upward
    public int solve2(int i , int j , int[][] grid , int[][] dp){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length) return 0;
        if(grid[i][j] == 0) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        int left = solve2(i-1 , j-1 , grid , dp);
        int mid = solve2(i-1 , j , grid , dp);
        int right = solve2(i-1 , j+1 , grid , dp);

        return dp[i][j] = 1 + Math.min(left , Math.min(mid , right));
    }
}