class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int[][] sortedMat = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                sortedMat[i][j] = mat[i][j];
            }
        }  

        for (int[] row : sortedMat) {
            Arrays.sort(row);
        }

        int maxRow = sortedMat[0][n - 1];
        int maxRowIdx = 0;

        for (int i = 0; i < m; i++) {
            if (sortedMat[i][n - 1] > maxRow) {
                maxRow = sortedMat[i][n - 1];
                maxRowIdx = i;
            }
        }

        int maxCol = mat[maxRowIdx][0];
        int maxColIdx = 0;

        for (int i = 0; i < n; i++) {
            if (mat[maxRowIdx][i] > maxCol) {
                maxCol = mat[maxRowIdx][i];
                maxColIdx = i;
            }
        }

        return new int[] {maxRowIdx, maxColIdx};
    }
}