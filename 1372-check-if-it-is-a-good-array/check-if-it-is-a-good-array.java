class Solution {
    public int gcd(int n1, int n2) {
        if (n1 == 0 || n2 == 0) {
            return n1 == 0 ? n2 : n1;
        }
        if (n1 == n2) {
            return n1;
        }

        return gcd(n2, n1 % n2);
    }

    public boolean isGoodArray(int[] nums) {
        if (nums.length < 2) {
            return nums[0] == 1;
        }

        int ans = gcd(nums[0], nums[1]);

        for (int i = 2; i < nums.length; i++) {
            ans = gcd(ans, nums[i]);
        }

        return ans == 1;
    }
}