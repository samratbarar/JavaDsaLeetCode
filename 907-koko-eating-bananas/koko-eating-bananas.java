class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = piles[0];

        for (int pile : piles) {
            max = Math.max(max, pile);
        }

        int len = piles.length;

        if (len == h) {
            return max;
        }

        int start = 1, end = max;
        int mid = start + (end - start) / 2;

        while (start <= end) {
            mid = start + (end - start) / 2;
            int hours = h;

            for (int i = 0; i < len; i++) {
                hours -= (piles[i] - 1) / mid + 1;

                if (hours < 0) {
                    break;
                }
            }

            if (hours >= 0) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return start;
    }
}