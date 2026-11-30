class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int currCount = 0;
        int maxCount = 0;

        for (int num : set) {
            if (set.contains(num - 1)) {
                continue;
            }

            int n = num;
            currCount = 0;

            while (set.contains(n)) {
                currCount++;
                n++;
            }

            maxCount = Math.max(maxCount, currCount);
        }

        return maxCount;
    }
}