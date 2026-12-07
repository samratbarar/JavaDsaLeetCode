class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int len = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        int left, right;

        Arrays.sort(nums);

        for (int i = 0; i < len - 2; i++) {
            if (i != 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            left = i + 1;
            right = len - 1;

            while (left < right) {
                int target = -nums[i];
                int sum = nums[left] + nums[right];

                if (sum == target) {
                    ArrayList<Integer> list = new ArrayList<>();

                    list.add(nums[i]);
                    list.add(nums[left]);
                    list.add(nums[right]);

                    ans.add(list);

                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }

                    left++;

                    while (left < right && nums[right] == nums[right - 1]) {
                        right--;
                    }

                    right--;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return ans;
    }
}