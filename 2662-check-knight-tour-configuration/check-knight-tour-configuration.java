class Solution {
    public boolean checkValidGrid(int[][] grid) {
        return check(grid, 0, 0, 0);
    }

    public boolean check(int[][] grid, int i, int j, int val) {
        int n = grid.length;
        if (i < 0 || j < 0 || i >= n || j >= n || grid[i][j] != val) {
            return false;
        }
        if (val == n * n - 1) {
            return true;
        }

        return check(grid, i + 2, j + 1, val + 1)
            || check(grid, i + 2, j - 1, val + 1)
            || check(grid, i + 1, j + 2, val + 1)
            || check(grid, i + 1, j - 2, val + 1)
            || check(grid, i - 2, j + 1, val + 1)
            || check(grid, i - 2, j - 1, val + 1)
            || check(grid, i - 1, j + 2, val + 1)
            || check(grid, i - 1, j - 2, val + 1);
    }
}