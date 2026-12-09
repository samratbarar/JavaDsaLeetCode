class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int max = mat[0][0];
        int[] ans = new int[2];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] > max) {
                    max = mat[i][j];
                    ans[0] = i; 
                    ans[1] = j;
                }
            }
        }

        return ans;
    }
}