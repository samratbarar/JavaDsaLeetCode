class Solution {
    private long sideSum(int peak, int length) {
        int minLength = Math.min(length, peak - 1);
        long sumAP = (long)minLength * (2 * peak - minLength - 1) / 2; 
        long sumOnes = (long)(length - minLength);

        return sumAP + sumOnes;
    }

    public int maxValue(int n, int index, int maxSum) {
        int start = 1;
        int end = maxSum;
        int mid = start + (end - start) / 2;

        while (start <= end) {
            mid = start + (end - start) / 2;
            long sum = sideSum(mid, index) + mid + sideSum(mid, n - index - 1);

            if (sum <= maxSum) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return end;
    }
}