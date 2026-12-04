class Solution {
    private static final int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length, m = grid[0].length;
        int maxArea = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1)
                    maxArea = Math.max(maxArea, bfs(grid, i, j));
            }
        }
        return maxArea;
    }

    private int bfs(int[][] grid, int i, int j) {
        Queue<int[]> que = new LinkedList<>();
        int res = 1;
        grid[i][j] = 0;
        que.add(new int[]{i, j});

        while (!que.isEmpty()) {
            int[] node = que.poll();
            int row = node[0], col = node[1];

            for(int[] dir: directions) {
                int nr = row + dir[0], nc = col + dir[1];
                if (nr >= 0 && nr < grid.length && nc >= 0 && 
                nc < grid[0].length && grid[nr][nc] == 1) {
                    que.add(new int[]{nr, nc});
                    grid[nr][nc] = 0;
                    res++;
                }
            }
        }
        return res;
    }
}
