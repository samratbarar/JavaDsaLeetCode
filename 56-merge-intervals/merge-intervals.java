class Solution {
    public int[][] merge(int[][] intervals) {
        int[][] mergeIntervals = new int[intervals.length][2];
        int count = 0;

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int i = 0;

        for (i = 0; i < intervals.length; i++) {
            int newStarting = i;
            int ending = intervals[i][1];

            for (int j = i + 1; j < intervals.length; j++) {
                if (ending >= intervals[j][0]) {
                    ending = Math.max(intervals[j][1], ending);
                    newStarting = j;
                } else {
                    break;
                }
            }
 
            mergeIntervals[count++] = new int[] {intervals[i][0], ending};
            i = newStarting;
        }

        return Arrays.copyOf(mergeIntervals, count);
    }
}