class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> queue = new ArrayDeque<>();
        int freshOranges = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 2) {
                    queue.offer(new int[]{i, j});

                } else if (grid[i][j] == 1) {
                    freshOranges++;
                }
            } 
        }

        int time = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            boolean isFresh = false;

            for (int i = 0; i < size; i++) {
                int[] curr = queue.remove();
                int row = curr[0];
                int col = curr[1];
            
                if (row < grid.length - 1 && grid[row + 1][col] == 1) {
                    grid[row + 1][col] = 2;
                    queue.offer(new int[]{row + 1, col});
                    freshOranges--;
                    isFresh = true;
                } 

                if (row > 0 && grid[row - 1][col] == 1) {
                    grid[row - 1][col] = 2;
                    queue.offer(new int[]{row - 1, col});
                    freshOranges--;
                    isFresh = true;
                } 

                if (col < grid[0].length - 1 && grid[row][col + 1] == 1) {
                    grid[row][col + 1] = 2;
                    queue.offer(new int[]{row, col + 1});
                    freshOranges--;
                    isFresh = true;
                } 
                
                if (col > 0 && grid[row][col - 1] == 1) {
                    grid[row][col - 1] = 2;
                    queue.offer(new int[]{row, col - 1});
                    freshOranges--;
                    isFresh = true;
                } 
            }

            if (!isFresh) {
                continue;
            }

            time++;
        }

        if (freshOranges > 0) {
            return -1;
        } else {
            return time;
        }
    }
}