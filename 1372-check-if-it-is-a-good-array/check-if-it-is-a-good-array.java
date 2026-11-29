class Solution {
    public static int gcd(int n1, int n2) {
        int gcd = 1;
        int min = Math.min(n1,n2);

        for (int i = 1; i <= min; i++) {
            if (n1 % i == 0 && n2 % i == 0) {
                gcd = i;
            }
        }

        return gcd;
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