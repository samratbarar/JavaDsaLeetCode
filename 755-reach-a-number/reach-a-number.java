class Solution {
    public int reachNumber(int target) {
        target = Math.abs(target);
        int moves = 1;

        while (true) {
            long sum = (long)moves * (moves + 1) / 2;

            if (sum >= target && (sum - target) % 2 == 0) {
                break;
            }

            moves++;
        }

        return moves;
    }
}