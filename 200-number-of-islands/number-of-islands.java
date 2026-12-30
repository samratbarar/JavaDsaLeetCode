class Solution {
    public static void bfs(char[][] graph, boolean vis[][], int[] start) {
        Queue<int[]> q = new ArrayDeque<>();
        q.add(start);
        vis[start[0]][start[1]] = true;

        while (!q.isEmpty()) {
            int[] curr = q.remove();
            int row = curr[0];
            int col = curr[1];

            if (row < graph.length - 1 && graph[row + 1][col] == '1' && !vis[row + 1][col]) {
                q.offer(new int[] {row + 1, col});
                vis[row + 1][col] = true;
            }

            if (col < graph[0].length - 1 && graph[row][col + 1] == '1' && !vis[row][col + 1]) {
                q.offer(new int[] {row, col + 1});
                vis[row][col + 1] = true;
            }

            if (row > 0 && graph[row - 1][col] == '1' && !vis[row - 1][col]) {
                q.offer(new int[] {row - 1, col});
                vis[row - 1][col] = true;
            }

            if (col > 0 && graph[row][col - 1] == '1' && !vis[row][col - 1]) {
                q.offer(new int[] {row, col - 1});
                vis[row][col - 1] = true;
            }
        }
    }
    
    public int numIslands(char[][] grid) {
        boolean[][] vis = new boolean[grid.length][grid[0].length];
        int islands = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (!vis[i][j] && grid[i][j] == '1') {
                    bfs(grid, vis, new int[] {i, j});
                    islands++;
                }
            }
        }

        return islands;
    }
}