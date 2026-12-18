class Solution {
    public int maxFrequency(int[] nums, int k) {
        int ans = 0;
        Arrays.sort(nums);
        long sum = nums[0];
        int left = 0, right = 0;

        while (right != nums.length) {
            long cost = (long)nums[right] * (right - left + 1) - sum; 

            if (cost > k) {
                sum -= nums[left];
                left++;
                continue;
            }

            right++;
            if (right != nums.length) {
                sum += nums[right];
            }

            ans = Math.max(ans, right - left);
        }

        return ans;
    }
}