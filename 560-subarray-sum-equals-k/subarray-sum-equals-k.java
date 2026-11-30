class Solution {
    public int subarraySum(int[] nums, int k) {
        int[] prefix = new int[nums.length];
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            prefix[i] = sum;
        }

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int ans = 0;

        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(prefix[i] - k)) {
                ans += map.get(prefix[i] - k);
            }

            map.put(prefix[i], map.getOrDefault(prefix[i], 0) + 1);
        }

        return ans;
    }
}