class Solution {
    public int numIslands(char[][] grid) {
        boolean[][] vis = new boolean[grid.length][grid[0].length];
        int islands = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (!vis[i][j] && grid[i][j] == '1') {
                    Queue<int[]> q = new ArrayDeque<>();
                    q.add(new int[] {i, j});
                    vis[i][j] = true;

                    while (!q.isEmpty()) {
                        int[] curr = q.remove();
                        int row = curr[0];
                        int col = curr[1];

                        if (row < grid.length - 1 && grid[row + 1][col] == '1' && !vis[row + 1][col]) {
                            q.offer(new int[] {row + 1, col});
                            vis[row + 1][col] = true;
                        }

                        if (col < grid[0].length - 1 && grid[row][col + 1] == '1' && !vis[row][col + 1]) {
                            q.offer(new int[] {row, col + 1});
                            vis[row][col + 1] = true;
                        }

                        if (row > 0 && grid[row - 1][col] == '1' && !vis[row - 1][col]) {
                            q.offer(new int[] {row - 1, col});
                            vis[row - 1][col] = true;
                        }

                        if (col > 0 && grid[row][col - 1] == '1' && !vis[row][col - 1]) {
                            q.offer(new int[] {row, col - 1});
                            vis[row][col - 1] = true;
                        }
                    }

                islands++;
                }
            }
        }

        return islands;
    }
}