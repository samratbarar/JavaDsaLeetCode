class Solution {
    public int[] findRightInterval(int[][] intervals) {
        int len = intervals.length;
        int[] ans = new int[len];

        int[][] starting = new int[len][2];

        for (int i = 0; i < len; i++) {
            starting[i][0] = intervals[i][0];
            starting[i][1] = i;
        }

        Arrays.sort(starting, Comparator.comparingInt(a -> a[0]));

        for (int i = 0; i < len; i++) {
            int start = 0, end = len - 1;
            int mid = start + (end - start) / 2;
            boolean isEqual = false;

            if (starting[end][0] < intervals[i][1]) {
                ans[i] = -1;
                continue;
            }

            while (start <= end) {
                mid = start + (end - start) / 2;

                if (starting[mid][0] == intervals[i][1]) {
                    ans[i] = starting[mid][1];
                    isEqual = true;
                }

                if (starting[mid][0] < intervals[i][1]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }

            if (start < len && !isEqual) {
                ans[i] = starting[start][1];
            }
        }

        return ans;
    }
}