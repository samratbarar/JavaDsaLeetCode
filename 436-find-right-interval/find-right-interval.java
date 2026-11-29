class Solution {
    public int[] findRightInterval(int[][] intervals) {
        int len = intervals.length;
        int[] ans = new int[len];

        for (int i = 0; i < len; i++) {
            int min = Integer.MAX_VALUE;
            int minIdx = -1;

            for (int j = 0; j < len; j++) {
                if (intervals[i][1] <= intervals[j][0] && intervals[j][0] < min) {
                    min = intervals[j][0];
                    minIdx = j;
                }
            }

            ans[i] = minIdx;
        }

        return ans;
    }
}