class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int[] ans = new int[2]; 
        if (n == 1) {
            int max = 0;

            for (int i = 0; i < m; i++) {
                if (max < mat[i][0]) {
                    max = mat[i][0];
                    ans[0] = i;
                }
            }

            ans[1] = 0;

            return ans;
        }
        
        int start = 0, end = n - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            int max = 0;

            for (int i = 0; i < m; i++) {
                if (mat[i][mid] > max) {
                    max = mat[i][mid];
                    ans[0] = i;
                }
            }

            if (mid > 0 && max > mat[ans[0]][mid - 1] && mid < n - 1 && max > mat[ans[0]][mid + 1]) {
                ans[1] = mid;
                break;
            } else if (mid == 0 && max > mat[ans[0]][mid + 1]) {
                ans[1] = mid;
                break;
            } else if (mid == n - 1 && max > mat[ans[0]][mid - 1]) {
                ans[1] = mid;
                break;
            }

            if (mid > 0 && max < mat[ans[0]][mid - 1]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return ans;
    }
}