class Solution {
    public int minAbsoluteSumDiff(int[] nums1, int[] nums2) {
        int[] nums = new int[nums1.length];

        for (int i = 0; i < nums.length; i++) {
            nums[i] = nums1[i];
        }

        Arrays.sort(nums);
        long minDiffSum = 0;

        for (int i = 0; i < nums1.length; i++) {
            minDiffSum += Math.abs((long)nums1[i] - nums2[i]);
        }

        long actualDiffSum = minDiffSum;

        for (int i = 0; i < nums1.length; i++) {
            int start = 0, end = nums1.length - 1;
            int mid = start + (end - start) / 2;
            boolean isEqual = false;

            while (start <= end) {
                mid = start + (end - start) / 2;

                if (nums[mid] == nums2[i]) {
                    isEqual = true;
                    break;
                }

                if (nums[mid] < nums2[i]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }

            long diffSum = 0L;

            if (isEqual) {
                diffSum = actualDiffSum - Math.abs((long)nums1[i] - nums2[i]) + Math.abs((long)nums[mid] - nums2[i]);
            } else {
                if (end == -1) {
                    diffSum = actualDiffSum - Math.abs((long)nums1[i] - nums2[i]) + Math.abs((long)nums[start] - nums2[i]);
                } else if (start == nums.length) {
                    diffSum = actualDiffSum - Math.abs((long)nums1[i] - nums2[i]) + Math.abs((long)nums[end] - nums2[i]);
                } else {
                    if (Math.abs((long)nums[start] - nums2[i]) < Math.abs((long)nums[end] - nums2[i])) {
                        diffSum = actualDiffSum - Math.abs((long)nums1[i] - nums2[i]) + Math.abs((long)nums[start] - nums2[i]);
                    } else {
                        diffSum = actualDiffSum - Math.abs((long)nums1[i] - nums2[i]) + Math.abs((long)nums[end] - nums2[i]);
                    }
                }
            }

            minDiffSum = Math.min(minDiffSum, diffSum);
        }

        return (int)(minDiffSum % 1_000_000_007);
    }
}