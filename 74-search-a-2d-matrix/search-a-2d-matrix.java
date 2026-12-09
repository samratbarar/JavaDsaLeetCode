class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length - 1, n = matrix[0].length - 1; 

        if (target < matrix[0][0] || target > matrix[m][n]) {
            return false;
        }

        int start = 0, end = m;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (matrix[mid][0] == target) {
                return true;
            }

            if (matrix[mid][0] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        int row = end;
        start = 0;
        end = n;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (matrix[row][mid] == target) {
                return true;
            }

            if (matrix[row][mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return false;
    }
}