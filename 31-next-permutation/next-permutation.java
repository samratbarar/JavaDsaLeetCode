class Solution {
    public void nextPermutation(int[] nums) {
        int len = nums.length;
        boolean isDes = true;

        for (int i = 0; i < len - 1; i++) {
            if (nums[i] < nums[i + 1]) {
                isDes = false;
                break;
            }
        }

        if (isDes) {
            for (int i = 0; i < len / 2; i++) {
                int temp = nums[i];
                nums[i] = nums[len - i - 1];
                nums[len - i - 1] = temp;
            }
        } else {
            int idx = -1;

            for (int i = len - 1; i > 0; i--) {
                if (nums[i] > nums[i - 1]) {
                    idx = i;

                    for (int j = len - 1; j > i - 1; j--) {
                        if (nums[i - 1] < nums[j]) {
                            int temp = nums[j];
                            nums[j] = nums[i - 1];
                            nums[i - 1] = temp;
                            break;
                        }
                    }

                    break;
                }
            }

            int count = 0;
            for (int i = idx; i < (idx + len) / 2; i++) {
                int temp = nums[i];
                nums[i] = nums[len - count - 1];
                nums[len - count - 1] = temp;
                count++;
            }
        }
    }
}