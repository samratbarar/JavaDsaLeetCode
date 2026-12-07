class Solution {
    public int reachNumber(int target) {
        long targetL = Math.abs((long) target);
        int moves = 1;

        while (true) {
            long sum = (long)moves * (moves + 1) / 2;

            if (sum >= targetL && (sum - targetL) % 2 == 0) {
                break;
            }

            moves++;
        }

        return moves;
    }
}