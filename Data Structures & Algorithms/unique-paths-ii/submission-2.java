class Solution {
    int r, c;

    Integer[][] dp;
    public int solve(int i, int j, int[][] obstacleGrid){
        if(i>=r || j>=c || obstacleGrid[i][j]==1){
            return 0;
        }
        if(i==r-1 && j==c-1) return 1;

        if(dp[i][j] != null){
            return dp[i][j];
        }

        int moveDown = solve(i+1, j, obstacleGrid);
        int moveRight = solve(i, j+1, obstacleGrid);

        return dp[i][j] = (moveDown + moveRight);
    }

    public int solve2(int i, int j, int[][] obstacleGrid){
        if(i==r-1 && j==c-1) return 1;

        int moveDown = 0;
        if(i<r && obstacleGrid[i+1][j]!=1){
            moveDown = solve(i+1, j, obstacleGrid);
        } 
        int moveRight = 0;
        if(j<c && obstacleGrid[i][j+1]!=1){
            moveRight = solve(i, j+1, obstacleGrid);
        }
        return (moveDown + moveRight);
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        r = obstacleGrid.length;
        c = obstacleGrid[0].length;
        dp = new Integer[r+1][c+1];
        return solve(0, 0, obstacleGrid);
    }
}